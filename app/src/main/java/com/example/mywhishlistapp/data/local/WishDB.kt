package com.example.mywhishlistapp.data.local

import com.example.mywhishlistapp.data.WishDAO

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.mywhishlistapp.data.local.Wish

//Defines the actual Room database
//entities = [Wish::class] → this DB manages the wishTable.
//wishDao() → gives you access to DAO methods.


@Database(
    entities = [Wish::class], //different tables
    version = 1,
    exportSchema = false,
)
abstract class WishDB : RoomDatabase() {
    abstract fun  wishDao(): WishDAO
}
