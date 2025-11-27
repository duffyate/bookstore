package com.example.bookstore.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.bookstore.model.Book
import com.example.bookstore.repository.BookRepository
import com.example.bookstore.repository.CartRepository

class BookDetailViewModel : ViewModel() {
    private val bookRepository = BookRepository()
    private val cartRepository = CartRepository()

    private val _book = MutableStateFlow<Book?>(null)
    val book: StateFlow<Book?> = _book

    fun loadBook(bookId: Int) {
        _book.value = bookRepository.getBookById(bookId)
    }

    fun addToCart(book: Book) {
        cartRepository.addToCart(book)
    }
}