package com.example.bulgarianheritageguide.model

import androidx.annotation.StringRes
import com.example.bulgarianheritageguide.R

enum class Category(@StringRes val titleRes: Int) {
    ARCHITECTURE(R.string.category_architecture),
    ARCHAEOLOGY(R.string.category_archaeology),
    NATURE(R.string.category_nature),
    ART(R.string.category_art),
    CULTURE(R.string.category_culture)
}
