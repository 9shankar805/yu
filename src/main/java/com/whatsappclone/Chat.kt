package com.whatsappclone

data class Chat(
    val id: String = "",
    val name: String = "",
    val lastMessage: String = "",
    val timestamp: Long = 0,
    val profileImage: String = "",
    val unreadCount: Int = 0
)