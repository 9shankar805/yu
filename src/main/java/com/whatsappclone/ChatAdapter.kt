package com.whatsappclone

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.whatsappclone.databinding.ItemChatBinding
import java.text.SimpleDateFormat
import java.util.*

class ChatAdapter(
    private val chats: List<Chat>,
    private val onChatClick: (Chat) -> Unit
) : RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = ItemChatBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(chats[position])
    }

    override fun getItemCount() = chats.size

    inner class ChatViewHolder(private val binding: ItemChatBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(chat: Chat) {
            binding.apply {
                textViewName.text = chat.name
                textViewLastMessage.text = chat.lastMessage
                textViewTime.text = formatTime(chat.timestamp)
                
                if (chat.unreadCount > 0) {
                    textViewUnreadCount.text = chat.unreadCount.toString()
                    textViewUnreadCount.visibility = android.view.View.VISIBLE
                } else {
                    textViewUnreadCount.visibility = android.view.View.GONE
                }

                Glide.with(itemView.context)
                    .load(chat.profileImage)
                    .placeholder(R.drawable.ic_person)
                    .circleCrop()
                    .into(imageViewProfile)

                root.setOnClickListener { onChatClick(chat) }
            }
        }

        private fun formatTime(timestamp: Long): String {
            val now = System.currentTimeMillis()
            val diff = now - timestamp
            
            return when {
                diff < 86400000 -> SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(timestamp))
                diff < 604800000 -> SimpleDateFormat("EEE", Locale.getDefault()).format(Date(timestamp))
                else -> SimpleDateFormat("dd/MM/yy", Locale.getDefault()).format(Date(timestamp))
            }
        }
    }
}