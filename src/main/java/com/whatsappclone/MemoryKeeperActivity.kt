package com.whatsappclone

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.whatsappclone.databinding.ActivityMemoryKeeperBinding

class MemoryKeeperActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMemoryKeeperBinding
    private lateinit var memoryAdapter: MemoryAdapter
    private val memories = mutableListOf<Memory>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMemoryKeeperBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Memory Keeper"

        setupRecyclerView()
        loadSampleMemories()

        binding.fabAddMemory.setOnClickListener {
            // TODO: Open add memory dialog
        }

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        memoryAdapter = MemoryAdapter(memories)
        binding.recyclerViewMemories.apply {
            layoutManager = LinearLayoutManager(this@MemoryKeeperActivity)
            adapter = memoryAdapter
        }
    }

    private fun loadSampleMemories() {
        memories.addAll(listOf(
            Memory("First day at work", "Started my new job today! 😊", System.currentTimeMillis() - 86400000),
            Memory("Family dinner", "Had amazing dinner with family 🍽️❤️", System.currentTimeMillis() - 172800000),
            Memory("Weekend trip", "Beautiful sunset at the beach 🌅", System.currentTimeMillis() - 259200000)
        ))
        memoryAdapter.notifyDataSetChanged()
    }
}

data class Memory(
    val title: String,
    val description: String,
    val timestamp: Long,
    val emoji: String = "💭"
)