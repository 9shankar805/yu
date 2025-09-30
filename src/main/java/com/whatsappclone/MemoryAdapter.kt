package com.whatsappclone

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.whatsappclone.databinding.ItemMemoryBinding
import java.text.SimpleDateFormat
import java.util.*

class MemoryAdapter(private val memories: List<Memory>) : RecyclerView.Adapter<MemoryAdapter.MemoryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MemoryViewHolder {
        val binding = ItemMemoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MemoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MemoryViewHolder, position: Int) {
        holder.bind(memories[position])
    }

    override fun getItemCount() = memories.size

    inner class MemoryViewHolder(private val binding: ItemMemoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(memory: Memory) {
            binding.apply {
                textViewTitle.text = "${memory.emoji} ${memory.title}"
                textViewDescription.text = memory.description
                textViewDate.text = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date(memory.timestamp))
            }
        }
    }
}