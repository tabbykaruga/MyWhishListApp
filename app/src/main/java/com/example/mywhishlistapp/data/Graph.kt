package com.example.mywhishlistapp.data


import android.content.Context
import androidx.room.Room
import com.example.mywhishlistapp.data.local.WishDB
import com.example.mywhishlistapp.data.repo.WishRepository

// So Graph is like a manual dependency injection container.
// Instead of Dagger/Hilt, you’re managing dependencies yourself.
// to be executed only when needed

// BREAKDOWN OF GRAPH
// object ->used to declare a singleton(a class where one instance will exist in the application
// the Graph obj is used a service locater that will provide dependencies to the rest of the app.

object Graph {
  lateinit var database: WishDB

  // repository is created only once, the first time you access it(lazy)
  val wishRepository by lazy { WishRepository(wishDAO = database.wishDao()) }

  // to provide the necessary context
  fun provide(context: Context) {
    // databaseBuilder to create an instance of Room WishDatabase then assigned to a variable
    // database
    database = Room.databaseBuilder(context, WishDB::class.java, "wishList.db").build()
  }
}
