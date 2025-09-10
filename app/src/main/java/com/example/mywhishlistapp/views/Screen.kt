package com.example.mywhishlistapp.views
sealed class Screen(val route : String){
    object HomeScreen : Screen("home_screen")
    object AddUpdateWishScreen : Screen("add_update_wish_screen")

}