package com.example.mywhishlistapp

import android.app.Application
import com.example.mywhishlistapp.data.Graph

class WishListApp: Application(){
    override fun onCreate() {
        super.onCreate()
        Graph.provide(this)
    }
}