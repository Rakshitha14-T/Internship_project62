package com.jeevan.kashtakala

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jeevan.kashtakala.ui.screens.*
import com.jeevan.kashtakala.ui.theme.MyApplicationTheme
import com.jeevan.kashtakala.ui.viewmodel.AuthViewModel
import com.jeevan.kashtakala.ui.viewmodel.UserViewModel
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Ensure Firebase is initialized before UI
        FirebaseApp.initializeApp(this)
        
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val authViewModel: AuthViewModel = viewModel()
                val userViewModel: UserViewModel = viewModel()
                
                AppNavigation(authViewModel, userViewModel)
            }
        }
    }
}

@Composable
fun AppNavigation(
    authViewModel: AuthViewModel,
    userViewModel: UserViewModel
) {
    val navController = rememberNavController()
    var showSplash by remember { mutableStateOf(true) }

    if (showSplash) {
        SplashScreen(onSplashFinished = { showSplash = false })
    } else {
        val startDestination = if (authViewModel.currentUser != null) "main" else "login"
        
        NavHost(navController = navController, startDestination = startDestination) {
            composable("login") {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate("main") {
                            popUpTo("login") { inclusive = true }
                        }
                    },
                    onRegisterNavigate = {
                        navController.navigate("register")
                    },
                    viewModel = authViewModel
                )
            }
            composable("register") {
                RegisterScreen(
                    onBackToLogin = {
                        navController.popBackStack()
                    },
                    onRegisterSuccess = {
                        navController.navigate("main") {
                            popUpTo("login") { inclusive = true }
                        }
                    },
                    viewModel = authViewModel
                )
            }
            composable("main") {
                MainScaffold(authViewModel, userViewModel)
            }
        }
    }
}

@Composable
fun MainScaffold(
    authViewModel: AuthViewModel,
    userViewModel: UserViewModel
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    Box(modifier = Modifier.fillMaxSize()) {
        NavigationSuiteScaffold(
            navigationSuiteItems = {
                AppDestinations.entries.forEach { destination ->
                    item(
                        icon = {
                            Icon(
                                destination.icon,
                                contentDescription = destination.label
                            )
                        },
                        label = { Text(destination.label) },
                        selected = currentDestination == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        ) {
            NavHost(
                navController = navController,
                startDestination = AppDestinations.HOME.route,
                modifier = Modifier.padding()
            ) {
                composable(AppDestinations.HOME.route) { DashboardScreen(navController, userViewModel) }
                composable(AppDestinations.CATALOG.route) { CatalogScreen() }
                composable(AppDestinations.ESTIMATE.route) { EstimatorScreen() }
                composable(AppDestinations.QUOTES.route) { QuotesScreen() }
                composable(AppDestinations.PORTFOLIO.route) { PortfolioScreen() }
                composable(AppDestinations.PROFILE.route) { ProfileScreen(userViewModel, authViewModel) }
            }
        }

        // Profile button positioned safely
        if (currentDestination != AppDestinations.PROFILE.route) {
            IconButton(
                onClick = {
                    navController.navigate(AppDestinations.PROFILE.route)
                },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 48.dp, end = 16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

enum class AppDestinations(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    HOME("home", "Home", Icons.Default.Dashboard),
    CATALOG("catalog", "Catalog", Icons.Default.ListAlt),
    ESTIMATE("estimate", "Estimate", Icons.Default.Calculate),
    QUOTES("quotes", "Quotes", Icons.Default.ReceiptLong),
    PORTFOLIO("portfolio", "Portfolio", Icons.Default.PhotoLibrary),
    PROFILE("profile", "Profile", Icons.Default.Person),
}
