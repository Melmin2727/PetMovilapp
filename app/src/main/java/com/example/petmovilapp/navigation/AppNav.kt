package com.example.petmovilapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.petmovilapp.ui.viewmodel.PetViewModel
import com.example.petmovilapp.ui.viewmodel.ServiceViewModel
import com.example.petmovilapp.ui.viewmodel.AppointmentViewModel
import com.example.petmovilapp.ui.viewmodel.ProductViewModel

@Composable
fun AppNav(
    petViewModel: PetViewModel,
    serviceViewModel: ServiceViewModel,
    appointmentViewModel: AppointmentViewModel,
    productViewModel: ProductViewModel
) {
    val navController = rememberNavController()
    NavGraph(
        navController,
        petViewModel,
        serviceViewModel,
        appointmentViewModel,
        productViewModel
    )
}
