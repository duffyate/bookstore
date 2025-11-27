package com.example.bookstore.repository

import com.example.bookstore.model.Book
import com.example.bookstore.data.MockData

class BookRepository {
    private val books: List<Book> = MockData.books

    fun getBooks(): List<Book> {
        return books
    }

    fun getBookById(id: Int): Book? {
        return books.find { it.id == id }
    }
}