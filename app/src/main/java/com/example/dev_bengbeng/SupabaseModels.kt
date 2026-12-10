package com.example.dev_bengbeng

import com.google.gson.annotations.SerializedName

data class UserModel(
    val id: Long? = null,
    val username: String,
    val email: String,
    val password: String
)

data class NoteModel(
    val id: Long? = null,
    val title: String,
    val content: String
)

data class MessageModel(
    val id: Long? = null,
    val sender: String,
    @SerializedName("message_text")
    val messageText: String
)