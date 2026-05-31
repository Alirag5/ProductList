package com.example.productlist.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.productlist.ui.screen.AddProductScreen
import com.example.productlist.ui.screen.ProductScreen
import com.example.productlist.viewmodel.ProductViewModel

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    val productViewModel: ProductViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.HOME
    ){
        composable(AppRoutes.HOME){
            ProductScreen(viewModel = productViewModel,
                navController = navController
            )
        }

        composable(AppRoutes.ADDPRODUCT){
            AddProductScreen(viewModel = productViewModel,
                navController = navController
            )
        }
    }
}