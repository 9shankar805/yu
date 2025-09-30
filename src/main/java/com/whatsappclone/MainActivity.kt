package com.whatsappclone

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.whatsappclone.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        
        // Load ChatsFragment by default
        if (savedInstanceState == null) {
            loadFragment(ChatsFragment())
            binding.bottomNavigation.selectedItemId = R.id.nav_chats
        }
        
        setupBottomNavigation()
        
        binding.fabNewChat.setOnClickListener {
            // TODO: Open new chat activity
        }
    }
    
    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_chats -> {
                    loadFragment(ChatsFragment())
                    binding.fabNewChat.show()
                    true
                }
                R.id.nav_status -> {
                    loadFragment(StatusFragment())
                    binding.fabNewChat.hide()
                    true
                }
                R.id.nav_calls -> {
                    loadFragment(CallsFragment())
                    binding.fabNewChat.hide()
                    true
                }
                R.id.nav_services -> {
                    loadFragment(ServicesFragment())
                    binding.fabNewChat.hide()
                    true
                }
                else -> false
            }
        }
    }
    
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.viewPager, fragment)
            .commit()
    }
}