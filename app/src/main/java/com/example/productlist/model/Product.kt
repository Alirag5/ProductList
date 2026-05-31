package com.example.productlist.model

// modelo de datos
data class Product(
    val id: Int,
    val nombre: String,
    val precio: Double,
    val enStock: Boolean
)

