package com.example.bookstore.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.bookstore.model.Book
import com.example.bookstore.model.CartItem
import com.example.bookstore.repository.CartRepository

class CartViewModel : ViewModel() {
    private val cartRepository = CartRepository()

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems

    private val _isPurchaseSuccessful = MutableStateFlow(false)
    val isPurchaseSuccessful: StateFlow<Boolean> = _isPurchaseSuccessful

    init {
        loadCartItems()
    }

    private fun loadCartItems() {
        _cartItems.value = cartRepository.getCartItems()
    }

    fun addToCart(book: Book) {
        cartRepository.addToCart(book)
        loadCartItems()
    }

    fun removeItem(cartItem: CartItem) {
        cartRepository.removeFromCart(cartItem.book.id)
        loadCartItems()
    }

    fun purchaseCart() {
        if (cartRepository.purchaseCart()) {
            _isPurchaseSuccessful.value = true
            loadCartItems()
        }
    }

    fun resetPurchaseState() {
        _isPurchaseSuccessful.value = false
    }
}