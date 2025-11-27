package com.example.bookstore.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookstore.viewmodel.BookDetailViewModel
import com.example.bookstore.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookDetailScreen(
    bookId: Int,
    viewModel: BookDetailViewModel = viewModel(),
    cartViewModel: CartViewModel = viewModel(),
    paddingValues: PaddingValues = PaddingValues(0.dp)
) {
    LaunchedEffect(bookId) {
        viewModel.loadBook(bookId)
    }

    val currentBook = viewModel.book.collectAsState().value

    if (currentBook != null) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            item {
                Image(
                    painter = painterResource(id = currentBook.drawableResId),
                    contentDescription = currentBook.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                Text(text = currentBook.title, style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Row {
                    Text(text = "Автор ", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                    Text(text = currentBook.author, style = MaterialTheme.typography.bodyMedium, color = Color.Blue)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = currentBook.description, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                Text(text = "${currentBook.price} ₽", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { cartViewModel.addToCart(currentBook) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0837E9)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(text = "Добавить в корзину")
                }
            }
        }
    }
}