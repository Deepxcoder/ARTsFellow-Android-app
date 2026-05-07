package com.artsfellow.app.presentation.navigation

sealed class Screen(val route: String) {
    object Landing : Screen("landing")
    object Home : Screen("home")
    object Gallery : Screen("gallery")
    object Details : Screen("details/{artworkId}") {
        fun createRoute(artworkId: String) = "details/$artworkId"
    }
    object Explore : Screen("explore")
    object Wishlist : Screen("wishlist")
    object ArtistRegistration : Screen("artist_reg")
    object Artists : Screen("artists")
    object Commission : Screen("commission")
    object CommandCenter : Screen("command_center")
    object Category : Screen("category/{categoryId}") {
        fun createRoute(categoryId: String) = "category/$categoryId"
    }
    object AccountDisabled : Screen("account_disabled")
    object Profile : Screen("profile")
    object ArtistDashboard : Screen("artist_dashboard")
    object MyArtwork : Screen("my_artwork")
    object ArtistOrders : Screen("artist_orders")
    object ArtistMessages : Screen("artist_messages")
    object ChatDetail : Screen("chat_detail/{name}") {
        fun createRoute(name: String) = "chat_detail/$name"
    }
    object ArtistSupport : Screen("artist_support")
    
    // Auth Flow
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object LoginQR : Screen("login_qr")
    object LoginOTP : Screen("login_otp")

    // Post-Purchase & Support
    object Orders : Screen("orders")
    object Cart : Screen("cart")
    object ShippingAddress : Screen("shipping_address")
    object CreateListing : Screen("create_listing")
    object Message : Screen("message")
    object Settings : Screen("settings")
    object Checkout : Screen("checkout")
    object Payment : Screen("payment")
    object OrderSuccess : Screen("order_success")
    
    // Masterpiece
    object Masterpiece : Screen("masterpiece/{artworkId}") {
        fun createRoute(artworkId: String) = "masterpiece/$artworkId"
    }
}
