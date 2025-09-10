package com.example.petmovilapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.petmovilapp.data.domain.usecase.*
import com.example.petmovilapp.data.local.AppDatabase
import com.example.petmovilapp.data.repo.*
import com.example.petmovilapp.navigation.NavGraph
import com.example.petmovilapp.theme.PetMovilappTheme
import com.example.petmovilapp.ui.viewmodel.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔹 Crear base de datos en memoria
        val db = Room.inMemoryDatabaseBuilder(applicationContext, AppDatabase::class.java).build()

        // 🔹 Repositorios
        val petRepository = PetRepository(db.petDao())
        val productRepository = ProductRepository(db.productDao())
        val serviceRepository = ServiceRepository(db.serviceDao())
        val appointmentRepository = AppointmentRepository(db.appointmentDao())

        // 🔹 Pet UseCases y ViewModel
        val getPetsUseCase = GetPetsUseCase(petRepository)
        val addPetUseCase = AddPetUseCase(petRepository)
        val updatePetUseCase = UpdatePetUseCase(petRepository)
        val deletePetUseCase = DeletePetUseCase(petRepository)

        val petViewModel = PetViewModel(
            getPetsUseCase,
            addPetUseCase,
            updatePetUseCase,
            deletePetUseCase
        )

        // 🔹 Product UseCases y ViewModel
        val getProductsUseCase = GetProductsUseCase(productRepository)
        val addProductUseCase = AddProductUseCase(productRepository)
        val updateProductUseCase = UpdateProductUseCase(productRepository)
        val deleteProductUseCase = DeleteProductUseCase(productRepository)

        val productViewModel = ProductViewModel(
            getProductsUseCase,
            addProductUseCase,
            updateProductUseCase,
            deleteProductUseCase
        )

        // 🔹 Service UseCases y ViewModel (sin repository)
        val getServicesUseCase = GetServicesUseCase(serviceRepository)
        val addServiceUseCase = AddServiceUseCase(serviceRepository)
        val updateServiceUseCase = UpdateServiceUseCase(serviceRepository)
        val deleteServiceUseCase = DeleteServiceUseCase(serviceRepository)

        val serviceViewModel = ServiceViewModel(
            getServicesUseCase,
            addServiceUseCase,
            updateServiceUseCase,
            deleteServiceUseCase
        )

        // 🔹 Appointment UseCases y ViewModel
        val getAppointmentsUseCase = GetAppointmentsUseCase(appointmentRepository)
        val addAppointmentUseCase = AddAppointmentUseCase(appointmentRepository)
        val updateAppointmentUseCase = UpdateAppointmentUseCase(appointmentRepository)
        val deleteAppointmentUseCase = DeleteAppointmentUseCase(appointmentRepository)

        val appointmentViewModel = AppointmentViewModel(
            getAppointmentsUseCase,
            addAppointmentUseCase,
            updateAppointmentUseCase,
            deleteAppointmentUseCase
        )

        // 🔹 Composable
        setContent {
            PetMovilappTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    NavGraph(
                        navController = navController,
                        petViewModel = petViewModel,
                        serviceViewModel = serviceViewModel,
                        appointmentViewModel = appointmentViewModel,
                        productViewModel = productViewModel
                    )
                }
            }
        }
    }
}
