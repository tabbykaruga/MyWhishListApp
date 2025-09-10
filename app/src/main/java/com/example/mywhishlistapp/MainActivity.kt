package com.example.mywhishlistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.mywhishlistapp.ui.theme.MyWhishListAppTheme
import com.example.mywhishlistapp.views.Navigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyWhishListAppTheme {
                Surface(modifier = Modifier.padding().fillMaxSize()) {
                    Navigation()
                }
            }
        }
    }
}

