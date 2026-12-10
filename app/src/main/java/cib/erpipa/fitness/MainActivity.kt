package cib.erpipa.fitness

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import cib.erpipa.fitness.ui.screen.EditProfileScreen
import cib.erpipa.fitness.ui.screen.ProfileScreen
import cib.erpipa.fitness.ui.training.TrainingScreen
import cib.erpipa.fitness.ui.screen.WeightTrackinScreen
import cib.erpipa.fitness.ui.theme.FitnessTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitnessTheme {
                FitnessApp()
            }
        }
    }
}

@Composable
fun FitnessApp() {
    var nom: String by remember { mutableStateOf("Alex") }
    var email: String by remember { mutableStateOf("alexhot@ot.com") }
    var dataNacimiento: String by remember { mutableStateOf("01/01/1999") }
    var genero: String by remember { mutableStateOf("Hombre") }
    var editando: Boolean by remember { mutableStateOf(false) }
    var peso: Double by remember { mutableStateOf(70.5) }
    var altura: Int by remember { mutableStateOf(170) }
    var objetivo: String by remember { mutableStateOf("Ganar musculo") }

    val navController = rememberNavController()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
                    label = { Text("Perfil") },
                    selected = currentRoute == "profile",
                    onClick = {
                        if (currentRoute != "profile") {
                            navController.navigate("profile") {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )

                NavigationBarItem(
                    icon = { Icon(Icons.Default.List, contentDescription = "Seguimiento") },
                    label = { Text("Seguimiento") },
                    selected = currentRoute == "weight",
                    onClick = {
                        if (currentRoute != "weight") {
                            navController.navigate("weight") {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )

                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Entreno") },
                    label = { Text("Entreno") },
                    selected = currentRoute == "training",
                    onClick = {
                        if (currentRoute != "training") {
                            navController.navigate("training") {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "profile",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("profile") {
                if (editando) {
                    EditProfileScreen(
                        nom = nom,
                        email = email,
                        dataNacimiento = dataNacimiento,
                        genero = genero,
                        peso = peso,
                        altura = altura,
                        objetivo = objetivo,
                        onGuardar = { nuevoNom, nuevoEmail, nuevaData, nuevoGenero, nuevoPeso, nuevaAltura, nuevoObjetivo ->
                            nom = nuevoNom
                            email = nuevoEmail
                            dataNacimiento = nuevaData
                            genero = nuevoGenero
                            peso = nuevoPeso
                            altura = nuevaAltura
                            objetivo = nuevoObjetivo
                            editando = false
                        }
                    )
                } else {
                    ProfileScreen(
                        nom = nom,
                        email = email,
                        dataNacimiento = dataNacimiento,
                        genero = genero,
                        peso = peso,
                        altura = altura,
                        objetivo = objetivo,
                        OnEditar = { editando = true }
                    )
                }
            }

            composable("weight") {
                WeightTrackinScreen(
                    peso = peso,
                    pesoObjetivo = 80.0,
                    altura = altura
                )
            }

            composable("training") {
                TrainingScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FitnessAppPreview() {
    FitnessTheme {
        FitnessApp()
    }
}
