package com.example.bookstore.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.bookstore.ui.screens.BookListScreen
import com.example.bookstore.ui.screens.BookDetailScreen
import com.example.bookstore.ui.screens.CartScreen
import com.example.bookstore.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetupNavGraph(navController: NavHostController) {
    val cartViewModel: CartViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "book_list"
    ) {
        composable("book_list") {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("Книжный магазин") },
                        actions = {
                            IconButton(onClick = { navController.navigate("cart") }) {
                                Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                            }
                        }
                    )
                }
            ) { paddingValues ->
                BookListScreen(
                    cartViewModel = cartViewModel,
                    paddingValues = paddingValues,
                    onBookSelected = { bookId ->
                        navController.navigate("book_detail/$bookId")
                    }
                )
            }
        }
        composable("book_detail/{bookId}") { backStackEntry ->
            val bookId = backStackEntry.arguments?.getString("bookId")?.toIntOrNull() ?: return@composable
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("Подробности о книге") },
                        navigationIcon = {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                            }
                        }
                    )
                }
            ) { paddingValues ->
                BookDetailScreen(
                    bookId = bookId,
                    cartViewModel = cartViewModel,
                    paddingValues = paddingValues
                )
            }
        }
        composable("cart") {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("Корзина") },
                        navigationIcon = {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                            }
                        }
                    )
                }
            ) { paddingValues ->
                CartScreen(
                    cartViewModel = cartViewModel,
                    paddingValues = paddingValues
                )
            }
        }
    }
}