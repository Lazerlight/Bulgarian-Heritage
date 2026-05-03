package com.example.bulgarianheritageguide.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityOptionsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bulgarianheritageguide.DetailActivity
import com.example.bulgarianheritageguide.HeritageApplication
import com.example.bulgarianheritageguide.R
import com.example.bulgarianheritageguide.adapter.HeritageAdapter
import com.example.bulgarianheritageguide.adapter.HeritageCardItem
import com.example.bulgarianheritageguide.databinding.FragmentFavoritesBinding
import com.example.bulgarianheritageguide.locale.AppLocale
import com.example.bulgarianheritageguide.viewmodel.FavoritesViewModel
import com.example.bulgarianheritageguide.viewmodel.FavoritesViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch

class FavoritesFragment : Fragment() {
    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FavoritesViewModel by viewModels {
        val app = requireActivity().application as HeritageApplication
        FavoritesViewModelFactory(app.repository, app.localeRevision)
    }

    private val adapter by lazy {
        HeritageAdapter(
            onItemClick = { item ->
                val intent = Intent(requireContext(), DetailActivity::class.java)
                    .putExtra(DetailActivity.EXTRA_ID, item.id)
                val options = ActivityOptionsCompat.makeCustomAnimation(
                    requireContext(),
                    R.anim.slide_in_right,
                    R.anim.fade_out
                )
                startActivity(intent, options.toBundle())
            },
            onFavoriteClick = { item, _ ->
                viewModel.removeFromFavorites(item.id)
            }
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerFavorites.adapter = adapter
        binding.recyclerFavorites.layoutManager = LinearLayoutManager(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    binding.textEmpty.visibility = if (state.items.isEmpty()) View.VISIBLE else View.GONE
                    val cardItems = state.items.map { item ->
                        HeritageCardItem(
                            item = item,
                            isFavorite = item.id in state.favoriteIds,
                            rating = state.ratings[item.id] ?: 0f
                        )
                    }
                    adapter.submitList(cardItems)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                val app = requireActivity().application as HeritageApplication
                app.localeRevision.drop(1).collectLatest {
                    if (_binding == null) return@collectLatest
                    val ctx = AppLocale.contextMatchingPersistedLocale(requireContext())
                    binding.textVisitedTitle.text = ctx.getString(R.string.visited_title)
                    binding.textVisitedSubtitle.text = ctx.getString(R.string.visited_subtitle)
                    binding.textEmpty.text = ctx.getString(R.string.visited_empty)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
