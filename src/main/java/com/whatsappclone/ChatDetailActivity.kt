package com.whatsappclone

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.whatsappclone.databinding.ActivityChatDetailBinding

class ChatDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityChatDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val chatName = intent.getStringExtra("CHAT_NAME") ?: "Chat"
        
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = chatName
        
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
}