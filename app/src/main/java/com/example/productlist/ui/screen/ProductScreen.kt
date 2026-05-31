package com.example.productlist.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.productlist.ui.navigation.AppRoutes
import com.example.productlist.viewmodel.ProductViewModel

// observa estado y renderiza UI
@Composable
fun ProductScreen(
    modifier: Modifier = Modifier,
    viewModel: ProductViewModel,
    navController: NavController
){
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize()){
        if(uiState.isLoading){
            Text("Cargando")
        }else{

            Text(
                "LISTA DE PRODUCTOS",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(48.dp),
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )

            TextField(
                value = uiState.searchText,
                onValueChange = {viewModel.updateSearch(it)},
                label = {Text("Filtro por nombre")},
                modifier = Modifier.fillMaxWidth()
            )

            Card(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.inverseOnSurface
                )
            ){
                LazyColumn{
                    items(uiState.products){ product ->
                        Text("ID: ${product.id}")
                        Text("Producto: ${product.nombre}")
                        Text("Precio: $${product.precio}")
                        Text("En Stock: ${product.enStock}")
                        Text("")
                        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
                    }
                }
            }

            Button(
                modifier= Modifier.fillMaxWidth(),
                onClick = {
                    navController.navigate(AppRoutes.ADDPRODUCT)
                }
            ){
                Text("Agregar producto nuevo")
            }
        }
    }
}

/*
@Preview(showBackground = true)
@Composable
fun ProductScreenPreview(){
    ProductScreen(
        Modifier,
        ProductViewModel(),
        rememberNavController()
    )
}
*/