package com.example.bookstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookstore.viewmodel.BookListViewModel
import com.example.bookstore.viewmodel.CartViewModel
import com.example.bookstore.ui.components.BookCard

@Composable
fun BookListScreen(
    viewModel: BookListViewModel = viewModel(),
    cartViewModel: CartViewModel = viewModel(),
    onBookSelected: (Int) -> Unit,
    paddingValues: PaddingValues = PaddingValues(0.dp)
) {
    val books = viewModel.books.collectAsState().value

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .padding(16.dp)) {
        Text(text = "Список книг", style = MaterialTheme.typography.headlineLarge)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(books) { book ->
                BookCard(
                    book = book,
                    cartViewModel = cartViewModel,
                    onClick = { onBookSelected(book.id) }
                )
            }
        }
    }
}