package com.example.bulgarianheritageguide

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.MenuItemCompat
import androidx.fragment.app.commit
import com.example.bulgarianheritageguide.databinding.ActivityMainBinding
import com.example.bulgarianheritageguide.locale.AppLocale
import com.example.bulgarianheritageguide.ui.FavoritesFragment
import com.example.bulgarianheritageguide.ui.ListFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        bindLocalizedChrome(this)

        binding.toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_language_bg -> {
                    AppLocale.setLocale(this, AppLocale.TAG_BG)
                    binding.root.post { bindLocalizedChrome(this@MainActivity) }
                    true
                }
                R.id.action_language_en -> {
                    AppLocale.setLocale(this, AppLocale.TAG_EN)
                    binding.root.post { bindLocalizedChrome(this@MainActivity) }
                    true
                }
                else -> false
            }
        }

        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                replace(R.id.mainContainer, ListFragment())
            }
        }

        binding.bottomNavigation.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.navigation_list -> {
                    supportFragmentManager.commit { replace(R.id.mainContainer, ListFragment()) }
                    true
                }
                R.id.navigation_favorites -> {
                    supportFragmentManager.commit { replace(R.id.mainContainer, FavoritesFragment()) }
                    true
                }
                else -> false
            }
        }
    }

    /**
     * Inflate toolbar and bottom navigation from code so titles use the activity’s
     * localized [Context] (XML `app:menu` can otherwise keep default-locale labels).
     */
    private fun bindLocalizedChrome(context: Context) {
        val stringsCtx = AppLocale.contextMatchingPersistedLocale(context)
        binding.toolbar.apply {
            menu.clear()
            inflateMenu(R.menu.main_menu)
            title = stringsCtx.getString(R.string.app_name_bg)
            listOf(R.id.action_language_bg, R.id.action_language_en).forEach { menuId ->
                menu.findItem(menuId)?.let { MenuItemCompat.setIconTintList(it, null) }
            }
        }
        binding.bottomNavigation.apply {
            menu.clear()
            inflateMenu(R.menu.bottom_nav_menu)
            menu.findItem(R.id.navigation_list)?.title = stringsCtx.getString(R.string.navigation_list)
            menu.findItem(R.id.navigation_favorites)?.title = stringsCtx.getString(R.string.navigation_visited)
        }
    }
}
