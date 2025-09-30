package com.whatsappclone

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.whatsappclone.databinding.FragmentChatsBinding

class ChatsFragment : Fragment() {
    private var _binding: FragmentChatsBinding? = null
    private val binding get() = _binding!!
    private lateinit var chatAdapter: ChatAdapter
    private val chats = mutableListOf<Chat>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentChatsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        loadChats()
    }

    private fun setupRecyclerView() {
        chatAdapter = ChatAdapter(chats) { chat ->
            val intent = android.content.Intent(requireContext(), ChatDetailActivity::class.java)
            intent.putExtra("CHAT_NAME", chat.name)
            startActivity(intent)
        }
        binding.recyclerViewChats.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = chatAdapter
        }
    }

    private fun loadChats() {
        chats.clear()
        chats.addAll(listOf(
            Chat("1", "John Doe", "Hey there! How are you?", System.currentTimeMillis() - 300000, "", 2),
            Chat("2", "Jane Smith", "See you tomorrow!", System.currentTimeMillis() - 3600000, "", 0),
            Chat("3", "Mike Johnson", "Thanks for the help", System.currentTimeMillis() - 7200000, "", 1),
            Chat("4", "Sarah Wilson", "Good morning!", System.currentTimeMillis() - 86400000, "", 0),
            Chat("5", "David Brown", "Let's meet at 5 PM", System.currentTimeMillis() - 172800000, "", 3)
        ))
        chatAdapter.notifyDataSetChanged()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}