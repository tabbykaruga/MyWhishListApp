package com.example.mywhishlistapp.views

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.rememberScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mywhishlistapp.R
import com.example.mywhishlistapp.data.local.Wish
import com.example.mywhishlistapp.viewModel.WishViewModel
import kotlinx.coroutines.launch

@Composable
fun AddUpdateWishItemView(id: Long, viewModel: WishViewModel, navController: NavController) {
  val snackMsg = remember { mutableStateOf("") }
  // to run sync methods --the suspend methods
  val scope = rememberCoroutineScope()
  // taking care of the state of the things in the scaffold
  val scaffoldState = rememberScaffoldState()
  val context = LocalContext.current

  if (id != 0L) {
    val wish = viewModel.getWishById(id).collectAsState(initial = Wish(0L, "", ""))
    viewModel.wishTitleState = wish.value.title
    viewModel.wishDescriptionState = wish.value.description
  } else {
    viewModel.wishTitleState = ""
    viewModel.wishDescriptionState = ""
  }

  Scaffold(
      scaffoldState = scaffoldState,
      topBar = {
          AppBarView(
              title =
                  if (id != 0L) stringResource(id = R.string.update_wish)
                  else stringResource(id = R.string.add_wish),
              onBackNavClicked = { navController.navigateUp() },
          )
      },
      modifier = Modifier.windowInsetsPadding(WindowInsets.systemBars),
      backgroundColor = MaterialTheme.colors.surface,
  ) { paddingValues: PaddingValues ->
    Column(
        modifier = Modifier.padding(paddingValues).wrapContentSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
      Spacer(modifier = Modifier.height(10.dp))
      WishTextField(
          "Title",
          viewModel.wishTitleState,
          onValueChange = { viewModel.onWishTitleChange(it) },
      )
      Spacer(modifier = Modifier.height(10.dp))
      WishTextField(
          label = "Description",
          value = viewModel.wishDescriptionState,
          onValueChange = { viewModel.onWishDescriptionChange(it) },
      )
      Spacer(modifier = Modifier.height(15.dp))
      Button(
          onClick = {
            if (
                viewModel.wishTitleState.isNotEmpty() && viewModel.wishDescriptionState.isNotEmpty()
            ) {
              if (id != 0L) {
                  //add all the variables including id
                viewModel.updateWish(
                    Wish(
                        id = id,
                        title = viewModel.wishTitleState.trim(),
                        description = viewModel.wishDescriptionState.trim(),
                    )
                )
                // snackMsg.value = "Wish updated Successfully."
                Toast.makeText(context, "Wish updated Successfully. ", Toast.LENGTH_LONG).show()
              } else {
                viewModel.addWish(
                    Wish(
                        title = viewModel.wishTitleState.trim(),
                        description = viewModel.wishDescriptionState.trim(),
                    )
                )
                Toast.makeText(context, "Wish added Successfully. ", Toast.LENGTH_LONG).show()
                // snackMsg.value = "Wish added Successfully."
              }
            } else {
              Toast.makeText(context, "Enter fields to crete a Wish. ", Toast.LENGTH_LONG).show()
              // snackMsg.value = "Enter fields to crete a Wish"
            }
            scope.launch {
              // scaffoldState.snackbarHostState.showSnackbar(snackMsg.value)
              navController.navigateUp()
            }
          },
          colors =
              ButtonDefaults.buttonColors(backgroundColor = colorResource(R.color.app_bar_color)),
      ) {
        Text(
            text =
                if (id != 0L) stringResource(id = R.string.update_wish)
                else stringResource(id = R.string.add_wish),
            style = TextStyle(fontSize = 18.sp, color = Color.White),
        )
      }
    }
  }
}

@Composable
fun WishTextField(label: String, value: String, onValueChange: (String) -> Unit) {
  OutlinedTextField(
      value = value,
      onValueChange = onValueChange,
      label = { Text(label) },
      modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
  )
}
