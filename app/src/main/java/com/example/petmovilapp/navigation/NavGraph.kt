package com.example.petmovilapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.petmovilapp.data.local.entity.Pet
import com.example.petmovilapp.data.local.entity.Service
import com.example.petmovilapp.ui.screens.auth.LoginScreen
import com.example.petmovilapp.ui.screens.home.HomeScreen
import com.example.petmovilapp.ui.screens.pet.PetListScreen
import com.example.petmovilapp.ui.screens.pet.PetFormScreen
import com.example.petmovilapp.ui.screens.service.ServiceListScreen
import com.example.petmovilapp.ui.screens.service.ServiceFormScreen
import com.example.petmovilapp.ui.screens.appointment.AppointmentListScreen
import com.example.petmovilapp.ui.screens.appointment.AppointmentFormScreen
import com.example.petmovilapp.ui.screens.auth.RegisterScreen
import com.example.petmovilapp.ui.screens.store.ProductListScreen
import com.example.petmovilapp.ui.screens.store.ProductFormScreen
import com.example.petmovilapp.ui.viewmodel.PetViewModel
import com.example.petmovilapp.ui.viewmodel.ServiceViewModel
import com.example.petmovilapp.ui.viewmodel.AppointmentViewModel
import com.example.petmovilapp.ui.viewmodel.ProductViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    petViewModel: PetViewModel,
    serviceViewModel: ServiceViewModel,
    appointmentViewModel: AppointmentViewModel,
    productViewModel: ProductViewModel
) {

    // Tomamos los datos directamente de Room
    val pets = petViewModel.pets.collectAsState(initial = emptyList()).value
    val services = serviceViewModel.services.collectAsState(initial = emptyList()).value

    NavHost(navController = navController, startDestination = AppRoute.LOGIN) {

        // Login
        composable(AppRoute.LOGIN) {
            LoginScreen(
                onLogin = { username, password ->
                    // lógica de login
                    navController.navigate(AppRoute.HOME)
                },
                onNavigateToRegister = {
                    navController.navigate(AppRoute.REGISTER)
                },
                onLoginWithGoogle = {
                    // login con google
                    navController.navigate(AppRoute.HOME)
                }
            )
        }
        composable(AppRoute.REGISTER) {
            RegisterScreen(
                onRegister = {
                    // Aquí puedes agregar la lógica de registro con Room o Firebase
                    // Por ejemplo, validar campos y guardar usuario
                    // Luego navegar al Home:
                    navController.navigate(AppRoute.HOME) {
                        popUpTo(AppRoute.REGISTER) { inclusive = true }
                    }
                },
                onNavigateBack = {
                    // Simplemente volver al login
                    navController.popBackStack()
                }
            )
        }

        // Home
        composable(AppRoute.HOME) {
            HomeScreen(
                onNavigateToPets = { navController.navigate(AppRoute.PET_LIST) },
                onNavigateToServices = { navController.navigate(AppRoute.SERVICE_LIST) },
                onNavigateToAppointments = { navController.navigate(AppRoute.APPOINTMENT_LIST) },
                onNavigateToStore = { navController.navigate(AppRoute.PRODUCT_LIST) }
            )
        }

        // Pet Screens
        composable(AppRoute.PET_LIST) {
            PetListScreen(
                viewModel = petViewModel,
                onAddClick = { navController.navigate(AppRoute.PET_FORM) }
            )
        }
        composable(AppRoute.PET_FORM) {
            PetFormScreen(
                viewModel = petViewModel,
                onSave = { navController.popBackStack() }
            )
        }

        // Service Screens
        composable(AppRoute.SERVICE_LIST) {
            ServiceListScreen(
                viewModel = serviceViewModel,
                onAddClick = { navController.navigate(AppRoute.SERVICE_FORM) }
            )
        }
        composable(AppRoute.SERVICE_FORM) {
            ServiceFormScreen(
                viewModel = serviceViewModel,
                onSave = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }

        // Appointment Screens
        composable(AppRoute.APPOINTMENT_LIST) {
            AppointmentListScreen(
                viewModel = appointmentViewModel,
                pets = pets,       // Room entity list
                services = services, // Room entity list
                onAddClick = { navController.navigate(AppRoute.APPOINTMENT_FORM) }
            )
        }

        composable(AppRoute.APPOINTMENT_FORM) {
            AppointmentFormScreen(
                pets = pets,       // Room entity
                services = services, // Room entity
                onSaveClick = { petId, serviceId, date, notes ->
                    appointmentViewModel.addAppointment(petId, serviceId, date, notes)
                    navController.popBackStack()
                },
                onCancelClick = { navController.popBackStack() }
            )
        }

        // Product Screens
        composable(AppRoute.PRODUCT_LIST) {
            ProductListScreen(
                viewModel = productViewModel,
                onAddClick = { navController.navigate(AppRoute.PRODUCT_FORM) }
            )
        }
        composable(AppRoute.PRODUCT_FORM) {
            ProductFormScreen(
                viewModel = productViewModel,
                onSave = { navController.popBackStack() }
            )
        }
    }
}
