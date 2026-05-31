package com.example.productlist.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.productlist.viewmodel.ProductViewModel

@Composable
fun AddProductScreen(
    modifier: Modifier = Modifier,
    viewModel: ProductViewModel,
    navController: NavController
){
    val uiState by viewModel.uiState.collectAsState()
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }

    Column{
        Text(
            "NUEVO PRODUCTO",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(48.dp),
            color = Color.Black,
            fontWeight = FontWeight.Bold
        )

        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = {Text("Nombre del producto")},
            modifier = Modifier.fillMaxWidth()

        )

        TextField(
            value = precio,
            onValueChange = { precio = it },
            label = {Text("Precio del producto")},
            modifier = Modifier.fillMaxWidth()
        )

        Row() {
            Button(
                onClick = {
                    viewModel.addProduct(nombre,precio = precio.toDouble()
                    )
                    navController.popBackStack()
                }
            ){
                Text("Agregar")
            }

            Button(
                onClick = {
                    navController.popBackStack()
                }
            ){
                Text("Volver")
            }
        }
    }
}