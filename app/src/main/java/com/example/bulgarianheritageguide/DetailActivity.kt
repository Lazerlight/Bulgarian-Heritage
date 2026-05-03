package com.example.bulgarianheritageguide

import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.viewModels
import androidx.annotation.AnimRes
import androidx.core.app.ActivityOptionsCompat
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.bulgarianheritageguide.databinding.ActivityDetailBinding
import com.example.bulgarianheritageguide.locale.AppLocale
import com.example.bulgarianheritageguide.viewmodel.DetailViewModel
import com.example.bulgarianheritageguide.viewmodel.DetailViewModelFactory
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

class DetailActivity : AppCompatActivity(), TextToSpeech.OnInitListener {
    private lateinit var binding: ActivityDetailBinding
    private var tts: TextToSpeech? = null
    private var isTtsReady = false
    private var isSpeaking = false
    private var isUpdatingRatingBar = false
    private var lastDescriptionToRead: String = ""

    private val viewModel: DetailViewModel by viewModels {
        DetailViewModelFactory(
            (application as HeritageApplication).repository,
            intent.getIntExtra(EXTRA_ID, -1)
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val extraBottom = resources.getDimensionPixelSize(R.dimen.detail_scroll_bottom_inset_extra)
        val minBottom = resources.getDimensionPixelSize(R.dimen.detail_scroll_bottom_min_padding)
        ViewCompat.setOnApplyWindowInsetsListener(binding.scrollDetail) { view, windowInsets ->
            val nav = windowInsets.getInsets(WindowInsetsCompat.Type.navigationBars())
            view.updatePadding(bottom = maxOf(nav.bottom + extraBottom, minBottom))
            windowInsets
        }

        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    closeWithAnimation()
                }
            }
        )

        tts = TextToSpeech(this, this)

        binding.buttonBack.setOnClickListener { closeWithAnimation() }
        binding.buttonToggleFavorite.setOnClickListener { onVisitedButtonClicked() }
        binding.buttonToggleReadAloud.setOnClickListener { toggleReadAloud() }
        binding.ratingBar.setOnRatingBarChangeListener { _, rating, fromUser ->
            if (fromUser && !isUpdatingRatingBar) {
                viewModel.setRating(rating)
            }
        }
        updateReadButtonUi()

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    val item = state.item ?: return@collect
                    binding.textTitle.text = item.name
                    binding.textCategory.text = getString(item.category.titleRes)
                    binding.textDescription.text = item.fullDescription
                    lastDescriptionToRead = item.fullDescription
                    isUpdatingRatingBar = true
                    binding.ratingBar.rating = state.rating
                    isUpdatingRatingBar = false
                    binding.buttonToggleFavorite.text = if (state.isFavorite) {
                        getString(R.string.remove_from_visited)
                    } else {
                        getString(R.string.mark_visited)
                    }
                    binding.buttonMap.setOnClickListener {
                        val geo =
                            "geo:${item.latitude},${item.longitude}?q=${item.latitude},${item.longitude}(${item.name})"
                        val uri = geo.toUri()
                        val mapsIntent = Intent(Intent.ACTION_VIEW, uri).apply {
                            setPackage("com.google.android.apps.maps")
                        }
                        if (mapsIntent.resolveActivity(packageManager) != null) {
                            startActivity(mapsIntent)
                        } else {
                            startActivity(Intent(Intent.ACTION_VIEW, uri))
                        }
                    }

                    Glide.with(this@DetailActivity)
                        .load(item.imageUrl)
                        .centerCrop()
                        .diskCacheStrategy(DiskCacheStrategy.NONE)
                        .skipMemoryCache(true)
                        .placeholder(R.drawable.ic_image_placeholder)
                        .into(binding.imageHeritage)
                }
            }
        }
    }

    override fun onInit(status: Int) {
        if (status != TextToSpeech.SUCCESS) {
            Toast.makeText(this, R.string.tts_not_ready, Toast.LENGTH_SHORT).show()
            return
        }
        refreshTtsLanguageAndReadyState()
    }

    /**
     * Aligns the TTS engine with [AppLocale] (Bulgarian vs English), not only the device default.
     * @return whether the selected language is supported for synthesis
     */
    private fun refreshTtsLanguageAndReadyState(): Boolean {
        val engine = tts ?: return false
        val result = engine.setLanguage(ttsLocaleForApp())
        isTtsReady = result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED
        if (!isTtsReady) {
            val messageRes =
                if (AppLocale.currentTag(this) == AppLocale.TAG_EN) R.string.tts_en_not_available
                else R.string.tts_bg_not_available
            Toast.makeText(this, messageRes, Toast.LENGTH_SHORT).show()
        }
        return isTtsReady
    }

    private fun ttsLocaleForApp(): Locale =
        if (AppLocale.currentTag(this) == AppLocale.TAG_EN) Locale.forLanguageTag("en")
        else Locale("bg", "BG")

    private fun readDescriptionAloud() {
        if (tts == null) {
            Toast.makeText(this, R.string.tts_not_ready, Toast.LENGTH_SHORT).show()
            return
        }
        if (!refreshTtsLanguageAndReadyState()) return
        if (lastDescriptionToRead.isBlank()) return
        tts?.speak(lastDescriptionToRead, TextToSpeech.QUEUE_FLUSH, null, "heritage_description")
        isSpeaking = true
        updateReadButtonUi()
    }

    private fun toggleReadAloud() {
        if (isSpeaking) {
            tts?.stop()
            isSpeaking = false
            updateReadButtonUi()
        } else {
            readDescriptionAloud()
        }
    }

    private fun updateReadButtonUi() {
        if (isSpeaking) {
            binding.buttonToggleReadAloud.text = getString(R.string.stop_reading)
            binding.buttonToggleReadAloud.icon = ContextCompat.getDrawable(this, R.drawable.ic_stop)
            binding.buttonToggleReadAloud.contentDescription = getString(R.string.toggle_audio_stop)
        } else {
            binding.buttonToggleReadAloud.text = getString(R.string.read_aloud)
            binding.buttonToggleReadAloud.icon = ContextCompat.getDrawable(this, R.drawable.ic_play)
            binding.buttonToggleReadAloud.contentDescription = getString(R.string.toggle_audio_play)
        }
    }

    private fun onVisitedButtonClicked() {
        val state = viewModel.uiState.value
        val item = state.item ?: return
        if (state.isFavorite) {
            viewModel.toggleFavorite()
            return
        }
        if (!binding.buttonToggleFavorite.isEnabled) return
        binding.buttonToggleFavorite.isEnabled = false
        lifecycleScope.launch {
            try {
                viewModel.markAsVisited()
                if (isSpeaking) {
                    tts?.stop()
                    isSpeaking = false
                    updateReadButtonUi()
                }
                Toast.makeText(
                    this@DetailActivity,
                    getString(R.string.visit_congrats_message, item.name),
                    Toast.LENGTH_LONG
                ).show()
                delay(2_200)
                val nextId = viewModel.getNextHeritageIdAfterCurrent()
                if (nextId != null) {
                    val intent = Intent(this@DetailActivity, DetailActivity::class.java)
                        .putExtra(EXTRA_ID, nextId)
                    val options = ActivityOptionsCompat.makeCustomAnimation(
                        this@DetailActivity,
                        R.anim.slide_in_right,
                        R.anim.fade_out
                    )
                    startActivity(intent, options.toBundle())
                    finish()
                    applyOverrideCloseTransition(R.anim.slide_in_right, R.anim.slide_out_left)
                } else {
                    Toast.makeText(
                        this@DetailActivity,
                        getString(R.string.visit_last_object_message),
                        Toast.LENGTH_LONG
                    ).show()
                }
            } finally {
                binding.buttonToggleFavorite.isEnabled = true
            }
        }
    }

    private fun closeWithAnimation() {
        finish()
        applyOverrideCloseTransition(R.anim.fade_in, R.anim.slide_out_right)
    }

    private fun applyOverrideCloseTransition(@AnimRes enterAnim: Int, @AnimRes exitAnim: Int) {
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(Activity.OVERRIDE_TRANSITION_CLOSE, enterAnim, exitAnim)
        } else {
            @Suppress("DEPRECATION")
            overridePendingTransition(enterAnim, exitAnim)
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        isSpeaking = false
        tts = null
        super.onDestroy()
    }

    companion object {
        const val EXTRA_ID = "extra_heritage_id"
    }
}
