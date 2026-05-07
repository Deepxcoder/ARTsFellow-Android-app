package com.artsfellow.app.presentation.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.artsfellow.app.presentation.home.HomeScreen
import com.artsfellow.app.presentation.details.DetailsScreen
import com.artsfellow.app.presentation.gallery.GalleryScreen
import com.artsfellow.app.presentation.gallery.MasterpieceScreen
import com.artsfellow.app.presentation.artists.ArtistsScreen
import com.artsfellow.app.presentation.explore.ExploreScreen
import com.artsfellow.app.presentation.wishlist.WishlistScreen
import com.artsfellow.app.presentation.registration.ArtistRegScreen
import com.artsfellow.app.presentation.commission.CommissionScreen
import com.artsfellow.app.presentation.category.CategoryScreen
import com.artsfellow.app.presentation.account.AccountDisabledPopup
import com.artsfellow.app.presentation.account.CommandCenterScreen
import com.artsfellow.app.presentation.account.ProfileScreen
import com.artsfellow.app.presentation.auth.LoginScreen
import com.artsfellow.app.presentation.auth.LoginOTPScreen
import com.artsfellow.app.presentation.auth.LoginQRScreen
import com.artsfellow.app.presentation.auth.SignUpScreen
import com.artsfellow.app.presentation.landing.ArtsFellowLandingScreen
import com.artsfellow.app.presentation.auth.AuthViewModel
import com.artsfellow.app.presentation.auth.AuthState
import com.artsfellow.app.domain.models.UserRole
import com.artsfellow.app.presentation.account.OrdersScreen
import com.artsfellow.app.presentation.cart.CartScreen
import com.artsfellow.app.presentation.account.ShippingAddressScreen
import com.artsfellow.app.presentation.account.MessageScreen
import com.artsfellow.app.presentation.account.SettingsScreen
import com.artsfellow.app.presentation.admin.AdminDashboardScreen
import com.artsfellow.app.presentation.admin.AdminCommandCenterScreen
import com.artsfellow.app.presentation.theme.DeepBlack
import com.artsfellow.app.presentation.cart.CheckoutScreen
import com.artsfellow.app.presentation.cart.PaymentScreen
import com.artsfellow.app.presentation.cart.OrderSuccessScreen

@Composable
fun AppNavigation(
    navController: NavHostController,
    authViewModel: AuthViewModel
) {
    val authState by authViewModel.authState.collectAsState()

    // Centralized Auth Navigation
    LaunchedEffect(authState) {
        if (authState is AuthState.Success) {
            val user = (authState as AuthState.Success).user
            val destination = when (user.role) {
                UserRole.CUSTOMER -> Screen.Home.route
                UserRole.ARTIST -> Screen.ArtistDashboard.route
                UserRole.ADMIN -> "admin_dashboard"
                else -> Screen.Home.route
            }

            // Check if we are already on the destination to avoid loops
            val currentRoute = navController.currentDestination?.route
            if (currentRoute != destination) {
                navController.navigate(destination) {
                    // Pop up to landing or the auth screens to clear stack
                    popUpTo(Screen.Landing.route) { inclusive = false }
                }
            }
        } else if (authState is AuthState.Idle) {
             // Optional: Navigate to landing if not authenticated and not already on auth screens
             val currentRoute = navController.currentDestination?.route
             if (currentRoute != null &&
                 currentRoute != Screen.Landing.route &&
                 currentRoute != Screen.Login.route &&
                 currentRoute != Screen.SignUp.route &&
                 currentRoute != Screen.LoginOTP.route &&
                 currentRoute != Screen.LoginQR.route) {
                 navController.navigate(Screen.Landing.route) {
                     popUpTo(0) { inclusive = true }
                 }
             }
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Landing.route
    ) {
        composable(Screen.Landing.route) {
            ArtsFellowLandingScreen(
                onNavigateToSignUp = { navController.navigate(Screen.SignUp.route) },
                onNavigateToLogin = { navController.navigate(Screen.Login.route) }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(navController, authViewModel)
        }
        
        composable(Screen.SignUp.route) {
            SignUpScreen(navController, authViewModel)
        }
        
        composable("admin_dashboard") {
            AdminDashboardScreen(navController)
        }
        composable("admin_command_center") {
            AdminCommandCenterScreen(navController)
        }
        composable(Screen.LoginOTP.route) {
            LoginOTPScreen(navController, authViewModel)
        }
        composable(Screen.LoginQR.route) {
            LoginQRScreen(navController, authViewModel)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.Gallery.route) {
            GalleryScreen(navController)
        }
        composable(
            route = Screen.Details.route,
            arguments = listOf(navArgument("artworkId") { defaultValue = "default" })
        ) { entry ->
            val artworkId = entry.arguments?.getString("artworkId") ?: "default"
            DetailsScreen(artworkId, navController)
        }
        composable(Screen.Explore.route) {
            ExploreScreen(navController)
        }
        composable(Screen.Artists.route) {
            ArtistsScreen(navController)
        }
        composable(Screen.Wishlist.route) {
            WishlistScreen(navController)
        }
        composable(Screen.ArtistRegistration.route) {
            ArtistRegScreen(navController)
        }
        composable(Screen.Commission.route) {
            CommissionScreen(navController)
        }
        composable(Screen.ArtistDashboard.route) {
            com.artsfellow.app.presentation.artists.ArtistDashboardScreen(navController)
        }
        composable(Screen.MyArtwork.route) {
            com.artsfellow.app.presentation.artists.MyArtworkScreen(navController)
        }
        composable(Screen.ArtistOrders.route) {
            com.artsfellow.app.presentation.artists.ArtistOrdersScreen(navController)
        }
        composable(Screen.ArtistMessages.route) {
            com.artsfellow.app.presentation.artists.ArtistMessagesScreen(navController)
        }
        composable(
            route = Screen.ChatDetail.route,
            arguments = listOf(navArgument("name") { defaultValue = "User" })
        ) { entry ->
            val name = entry.arguments?.getString("name") ?: "User"
            com.artsfellow.app.presentation.artists.ChatDetailScreen(name, navController)
        }
        composable(Screen.ArtistSupport.route) {
            com.artsfellow.app.presentation.artists.ArtistSupportScreen(navController)
        }
        composable(Screen.CommandCenter.route) {
            CommandCenterScreen(navController)
        }
        composable(
            route = Screen.Category.route,
            arguments = listOf(navArgument("categoryId") { defaultValue = "default" })
        ) { entry ->
            val catId = entry.arguments?.getString("categoryId") ?: "default"
            CategoryScreen(catId, navController)
        }
        composable(Screen.AccountDisabled.route) {
            AccountDisabledPopup { navController.popBackStack() }
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController)
        }
        composable(Screen.Orders.route) {
            OrdersScreen(navController)
        }
        composable(Screen.Cart.route) {
            CartScreen(navController)
        }
        composable(Screen.ShippingAddress.route) {
            ShippingAddressScreen(navController)
        }
        composable(Screen.Message.route) {
            MessageScreen(navController)
        }
        composable(
            route = Screen.Masterpiece.route,
            arguments = listOf(navArgument("artworkId") { defaultValue = "default" })
        ) { entry ->
            val artworkId = entry.arguments?.getString("artworkId") ?: "default"
            MasterpieceScreen(artworkId, navController)
        }
        composable(Screen.Settings.route) {
            SettingsScreen(navController, authViewModel)
        }
        composable(Screen.CreateListing.route) {
            com.artsfellow.app.presentation.artists.CreateListingScreen(navController)
        }
        composable(Screen.Checkout.route) {
            CheckoutScreen(navController)
        }
        composable(Screen.Payment.route) {
            PaymentScreen(navController)
        }
        composable(Screen.OrderSuccess.route) {
            OrderSuccessScreen(navController)
        }
    }
}

@Composable
fun PlaceholderScreen(name: String, navController: NavHostController) {
    Box(
        modifier = Modifier.fillMaxSize()
            .background(DeepBlack),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "$name Screen (Coming Soon)",
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium
        )
    }
}
