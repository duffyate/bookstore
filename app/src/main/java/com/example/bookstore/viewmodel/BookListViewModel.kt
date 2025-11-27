package com.example.bookstore.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.bookstore.model.Book
import com.example.bookstore.repository.BookRepository

class BookListViewModel : ViewModel() {
    private val bookRepository = BookRepository()

    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books: StateFlow<List<Book>> = _books

    init {
        loadBooks()
    }

    private fun loadBooks() {
        _books.value = bookRepository.getBooks()
    }

    fun selectBook(book: Book) {
        // Логика выбора книги если нужна
    }
}