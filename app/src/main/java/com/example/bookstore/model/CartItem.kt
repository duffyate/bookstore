package com.example.bookstore.model

data class CartItem(
    val id: Int,
    val book: Book,
    val quantity: Int
)