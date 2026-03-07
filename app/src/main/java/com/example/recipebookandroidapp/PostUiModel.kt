package com.example.recipebookandroidapp

data class PostUiModel(
    val id: String,
    val title: String,
    val author: String,
    val timeAgo: String,
    val description: String,
    val imageUrl: String
)