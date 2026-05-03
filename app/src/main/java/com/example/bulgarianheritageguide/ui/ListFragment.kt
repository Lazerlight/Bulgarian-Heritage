package com.example.bulgarianheritageguide.ui

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityOptionsCompat
import androidx.core.widget.doAfterTextChanged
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
import com.example.bulgarianheritageguide.databinding.FragmentListBinding
import com.example.bulgarianheritageguide.locale.AppLocale
import com.example.bulgarianheritageguide.model.Category
import com.example.bulgarianheritageguide.viewmodel.ListViewModel
import com.example.bulgarianheritageguide.viewmodel.ListViewModelFactory
import com.google.android.material.chip.Chip
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch

class ListFragment : Fragment() {
    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ListViewModel by viewModels {
        val app = requireActivity().application as HeritageApplication
        ListViewModelFactory(app.repository, app.localeRevision)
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
            onFavoriteClick = { item, isFavorite ->
                viewModel.toggleFavorite(item.id, isFavorite)
            }
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerHeritage.adapter = adapter
        binding.recyclerHeritage.layoutManager = LinearLayoutManager(requireContext())
        setupCategoryChips(viewModel.uiState.value.selectedCategory)
        binding.editSearch.doAfterTextChanged {
            viewModel.onSearchQueryChanged(it?.toString().orEmpty())
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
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
                    applyListLocalizedStrings()
                    refreshCategoryChips()
                }
            }
        }
    }

    private fun applyListLocalizedStrings() {
        val ctx = AppLocale.contextMatchingPersistedLocale(requireContext())
        binding.textHeroTitle.text = ctx.getString(R.string.hero_title)
        binding.textHeroSubtitle.text = ctx.getString(R.string.hero_subtitle)
        binding.inputLayoutSearch.hint = ctx.getString(R.string.search_hint)
    }

    private fun refreshCategoryChips() {
        val selected = viewModel.uiState.value.selectedCategory
        binding.chipGroupCategories.removeAllViews()
        setupCategoryChips(selected)
    }

    private fun setupCategoryChips(selectedCategory: Category? = null) {
        val stringCtx = AppLocale.contextMatchingPersistedLocale(requireContext())
        val backgroundStates = ColorStateList(
            arrayOf(
                intArrayOf(android.R.attr.state_checked),
                intArrayOf()
            ),
            intArrayOf(
                requireContext().getColor(R.color.chip_selected),
                requireContext().getColor(android.R.color.transparent)
            )
        )
        val textStates = ColorStateList(
            arrayOf(
                intArrayOf(android.R.attr.state_checked),
                intArrayOf()
            ),
            intArrayOf(
                requireContext().getColor(R.color.primary_green),
                requireContext().getColor(R.color.text_primary)
            )
        )

        val allChip = Chip(requireContext()).apply {
            text = stringCtx.getString(R.string.category_all)
            isCheckable = true
            isChecked = selectedCategory == null
            chipBackgroundColor = backgroundStates
            setTextColor(textStates)
            chipStrokeWidth = 1f
            chipStrokeColor = ColorStateList.valueOf(requireContext().getColor(R.color.primary_green))
            setOnClickListener { viewModel.onCategorySelected(null) }
        }
        binding.chipGroupCategories.addView(allChip)

        Category.entries.forEach { category ->
            val chip = Chip(requireContext()).apply {
                text = stringCtx.getString(category.titleRes)
                isCheckable = true
                isChecked = selectedCategory == category
                chipBackgroundColor = backgroundStates
                setTextColor(textStates)
                chipStrokeWidth = 1f
                chipStrokeColor = ColorStateList.valueOf(requireContext().getColor(R.color.primary_green))
                setOnClickListener { viewModel.onCategorySelected(category) }
            }
            binding.chipGroupCategories.addView(chip)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
