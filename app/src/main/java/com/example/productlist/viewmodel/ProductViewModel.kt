package com.example.productlist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productlist.model.Product
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// maneja lógica y estado
class ProductViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProductUiState())
    val uiState = _uiState.asStateFlow()

    private var allProducts = listOf(
        Product(1, "Mouse", 50.00, false),
        Product(2, "Teclado", 100.00, true),
        Product(3, "Monitor", 300.00, false),
        Product(4, "CPU", 650.00, true),
        Product(5, "Audiculares", 60.00, false),
        )

    init {
        loadProducts()
    }

    fun loadProducts(){
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            delay(2000)
            _uiState.value = _uiState.value.copy(products = allProducts)
            _uiState.value = _uiState.value.copy(isLoading = false)
        }
    }

    fun updateSearch(nombre: String){
        _uiState.value = _uiState.value.copy(searchText = nombre)
        val filteredProducts = allProducts.filter { it.nombre.contains(nombre, ignoreCase = true) }
        _uiState.value = _uiState.value.copy(products = filteredProducts)
    }

    fun addProduct(nombre: String, precio: Double,){
        val idNuevo = allProducts.maxOf{it.id} + 1
        val newProduct = Product(idNuevo, nombre, precio, true)
        val newListProducts = allProducts + newProduct
        allProducts = newListProducts
        _uiState.value = _uiState.value.copy(products = newListProducts)
    }

    fun deleteProduct(idSelect: Int){
        val deleteList = allProducts.filter { it.id != idSelect }
        allProducts = deleteList
        _uiState.value = _uiState.value.copy(products = deleteList)
    }
}