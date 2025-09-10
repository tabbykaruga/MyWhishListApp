package com.example.mywhishlistapp.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mywhishlistapp.data.Graph
import com.example.mywhishlistapp.data.local.Wish
import com.example.mywhishlistapp.data.repo.WishRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class WishViewModel(private val wishRepository: WishRepository = Graph.wishRepository) :
    ViewModel() {
  var wishTitleState by mutableStateOf("")
  var wishDescriptionState by mutableStateOf("")

  fun onWishTitleChange(newTitle: String) {
    wishTitleState = newTitle
  }

  fun onWishDescriptionChange(newDescription: String) {
    wishDescriptionState = newDescription
  }

  // lateinit is a kotlin promise
  // a variable that will be initialized later
  lateinit var getAllWishes: Flow<List<Wish>>

  init {
    viewModelScope.launch { getAllWishes = wishRepository.getWishes() }
  }

  fun getWishById(id: Long): Flow<Wish> {
    return wishRepository.getAWishById(id)
  }

  fun addWish(wish: Wish) {
    // Dispatchers -> used for deciding the type of thread eg IO (input output)
    viewModelScope.launch(Dispatchers.IO) { wishRepository.addAWish(wish) }
  }

  fun updateWish(wish: Wish) {
    // Dispatchers -> used for deciding the type of thread eg IO (input output)
    viewModelScope.launch(Dispatchers.IO) { wishRepository.updateAWish(wish) }
  }

  fun deleteWish(wish: Wish) {
    // Dispatchers -> used for deciding the type of thread eg IO (input output)
    viewModelScope.launch(Dispatchers.IO) { wishRepository.deleteAWish(wish) }
  }
}