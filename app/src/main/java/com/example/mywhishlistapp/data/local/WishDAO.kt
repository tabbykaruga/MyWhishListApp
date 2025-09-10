package com.example.mywhishlistapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.mywhishlistapp.data.local.Wish
import kotlinx.coroutines.flow.Flow

// classes/methods that do not execute anything
// DATA ACCESS OBJECT(DAO) FOR MAKING DB QUERIES -- where you define CRUD operations.

@Dao
abstract class WishDAO {

  //  suspend functions → they can run safely in coroutines (Room runs them off the main thread).
  // Flow<List<Wish>> → Room automatically makes it a cold stream. Any change in the table will emit
  // a new list.Flow replaces the need for LiveData.

  @Insert(onConflict = OnConflictStrategy.IGNORE) abstract suspend fun addAWish(wishEntity: Wish)

  @Query("Select * from `wishTable`") abstract fun getAllWishes(): Flow<List<Wish>>

  @Query("select * from `wishTable` where id= :id") abstract fun getAWishById(id: Long): Flow<Wish>

  @Update() abstract suspend fun updateAWish(wishEntity: Wish)

  @Delete abstract suspend fun deleteAWish(wishEntity: Wish)
}
