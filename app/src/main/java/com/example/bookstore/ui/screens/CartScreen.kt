package com.example.bookstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookstore.viewmodel.CartViewModel
import com.example.bookstore.ui.components.CartItemView
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
fun CartScreen(
    cartViewModel: CartViewModel = viewModel(),
    paddingValues: PaddingValues = PaddingValues(0.dp)
) {
    val cartItems = cartViewModel.cartItems.collectAsState().value
    val isPurchaseSuccessful = cartViewModel.isPurchaseSuccessful.collectAsState().value

    if (isPurchaseSuccessful) {
        PurchaseSuccessDialog(
            onDismiss = { cartViewModel.resetPurchaseState() }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (cartItems.isEmpty()) {
            Text("Корзина пуста")
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(cartItems) { item ->
                    CartItemView(
                        cartItem = item,
                        onRemove = { cartViewModel.removeItem(item) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Итого: ${cartItems.sumOf { it.book.price * it.quantity }} ₽",
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { cartViewModel.purchaseCart() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0837E9)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Купить")
            }
        }
    }
}

@Composable
fun PurchaseSuccessDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Покупка прошла успешно") },
        text = { Text("Спасибо за покупку! Ваши товары были успешно куплены.") },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0837E9)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("OK")
            }
        },
        containerColor = androidx.compose.ui.graphics.Color.White
    )
}