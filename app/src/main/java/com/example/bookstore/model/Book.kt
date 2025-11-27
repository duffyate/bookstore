package com.example.bookstore.model
data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val price: Int,
    val description: String,
    val imageUrl: String,
    val drawableResId: Int = 0
)