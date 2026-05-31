package com.example.productlist.viewmodel

import com.example.productlist.model.Product

// estado visible de pantalla
data class ProductUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val searchText: String = "",
    val error: String? = null
    )