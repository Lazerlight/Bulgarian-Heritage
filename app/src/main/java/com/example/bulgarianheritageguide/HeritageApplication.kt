package com.example.bulgarianheritageguide

import android.app.Application
import androidx.room.Room
import com.example.bulgarianheritageguide.data.AppDatabase
import com.example.bulgarianheritageguide.locale.AppLocale
import com.example.bulgarianheritageguide.repository.HeritageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HeritageApplication : Application() {
    lateinit var repository: HeritageRepository
        private set

    private val _localeRevision = MutableStateFlow(0)
    val localeRevision: StateFlow<Int> = _localeRevision.asStateFlow()

    fun bumpLocaleRevision() {
        _localeRevision.value = _localeRevision.value + 1
    }

    override fun onCreate() {
        super.onCreate()
        AppLocale.applyPersistedLocales(this)
        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "heritage-db"
        )
            .fallbackToDestructiveMigration()
            .build()
        repository = HeritageRepository(
            appContext = applicationContext,
            favoriteDao = database.favoriteDao(),
            ratingDao = database.ratingDao()
        )
    }
}
