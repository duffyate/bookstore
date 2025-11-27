package com.example.bookstore.repository

import com.example.bookstore.model.Book
import com.example.bookstore.model.CartItem

class CartRepository {
    private val cartItems = mutableListOf<CartItem>()

    fun addToCart(book: Book) {
        val existingItem = cartItems.find { it.book.id == book.id }
        if (existingItem != null) {
            // Если книга уже в корзине, увеличиваем количество
            cartItems[cartItems.indexOf(existingItem)] = existingItem.copy(quantity = existingItem.quantity + 1)
        } else {
            // Добавляем новую книгу в корзину
            cartItems.add(CartItem(id = book.id, book = book, quantity = 1))
        }
    }

    fun removeFromCart(bookId: Int) {
        cartItems.removeAll { it.book.id == bookId }
    }

    fun getCartItems(): List<CartItem> {
        return cartItems
    }

    fun clearCart() {
        cartItems.clear()
    }

    fun purchaseCart(): Boolean {
        // Simulate a purchase process
        return cartItems.isNotEmpty().also {
            if (it) clearCart()
        }
    }
}