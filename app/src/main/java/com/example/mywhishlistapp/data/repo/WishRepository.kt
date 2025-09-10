package com.example.mywhishlistapp.data.repo

import com.example.mywhishlistapp.data.WishDAO
import com.example.mywhishlistapp.data.local.Wish
import kotlinx.coroutines.flow.Flow
//middle layer between DAO and ViewModel.
//Purpose: abstract database calls and keep data logic in one place.

class WishRepository(private val wishDAO: WishDAO) {
  //the @Query fun are not using suspend since that is been handled by Flow .
  //suspend lets you safely run long tasks (like Room database queries)
  //The function can be paused (suspended) and resumed later

  suspend fun addAWish(wish: Wish) {
    wishDAO.addAWish(wish)
  }

  fun getWishes(): Flow<List<Wish>> = wishDAO.getAllWishes()

  fun getAWishById(id: Long): Flow<Wish> {
    return wishDAO.getAWishById(id)
  }

  suspend fun updateAWish(wish: Wish) {
    wishDAO.updateAWish(wish)
  }

  suspend fun deleteAWish(wish: Wish) {
    wishDAO.deleteAWish(wish)
  }
}