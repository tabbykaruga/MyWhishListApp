package com.example.mywhishlistapp.views

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.FractionalThreshold
import androidx.compose.material.MaterialTheme
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.rememberDismissState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.mywhishlistapp.data.local.Wish
import com.example.mywhishlistapp.viewModel.WishViewModel

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HomeView(navController: NavController, viewModel: WishViewModel) {
  Scaffold(
      topBar = {
          AppBarView(
              title = "WishList",
          )
      },
      modifier = Modifier.windowInsetsPadding(WindowInsets.systemBars),
      containerColor = MaterialTheme.colors.surface,
      floatingActionButton = {
        FloatingActionButton(
            onClick = { navController.navigate(Screen.AddUpdateWishScreen.route + "/0L") },
            contentColor = Color.White,
            containerColor = Color.Black,
            modifier = Modifier.padding(all = 20.dp),
            elevation = FloatingActionButtonDefaults.elevation(12.dp),
        ) {
          Icon(
              imageVector = Icons.Default.Add,
              contentDescription = null,
          )
        }
      },
  ) { innerPadding ->
    val wishList = viewModel.getAllWishes.collectAsState(initial = listOf())
    LazyColumn(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
      items(wishList.value, key = { wish -> wish.id }) { wish ->
        val dismissState =
            rememberDismissState(
                confirmStateChange = {
                  if (it == DismissValue.DismissedToEnd || it == DismissValue.DismissedToStart) {
                    viewModel.deleteWish(wish)
                  }
                  true
                }
            )
        // swipe to delete
        SwipeToDismiss(
            state = dismissState,
            background = {
              val color by
                  animateColorAsState(
                      if (dismissState.dismissDirection == DismissDirection.EndToStart) Color.Red
                      else Color.Transparent,
                      label = "",
                  )
              val alignment = Alignment.CenterEnd
              Box(
                  Modifier.fillMaxSize().background(color).padding(horizontal = 20.dp),
                  contentAlignment = alignment,
              ) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Delete Icon Wish",
                    tint = Color.White,
                )
              }
            },
            directions = setOf(DismissDirection.EndToStart),
            dismissThresholds = { FractionalThreshold(0.25f) },
            dismissContent = {
              WishItem(wish = wish) {
                val id = wish.id
                navController.navigate(Screen.AddUpdateWishScreen.route + "/$id")
              }
            },
        )
      }
    }
  }
}

@Composable
fun WishItem(wish: Wish, onclick: () -> Unit) {
  Card(
      modifier =
          Modifier.fillMaxWidth().padding(top = 8.dp, start = 8.dp, end = 8.dp).clickable {
            onclick()
          },
      elevation = CardDefaults.cardElevation(10.dp),
      colors = CardDefaults.cardColors(Color.White),
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Text(wish.title, fontWeight = FontWeight.ExtraBold, color = Color.Black)
      Text(wish.description, color = Color.DarkGray)
    }
  }
}
