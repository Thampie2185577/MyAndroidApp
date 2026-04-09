package com.example.mybookshelf.crud

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mybookshelf.Shelf
import com.google.gson.Gson

@Composable
fun ShelfDetail(index: Int, shelf: Shelf, navController: NavController, modifier: Modifier = Modifier){
    Box() {
        Box(Modifier.padding(10.dp)) {
            IconButton(
                onClick = { navController.navigate("UserShelves") },
                modifier = Modifier
                    .size(50.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape
                    )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "Go back",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(25.dp)
                )
            }
        }

        Column(
            modifier = modifier.padding(top = 30.dp)
        ) {
            Text(text = "${shelf.shelfName} Gegevens".uppercase(),
                modifier = Modifier.fillMaxWidth(),
                style = TextStyle(
                    fontSize = 30.sp,
                    fontFamily = FontFamily.Cursive,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.W800
                ),
                color = MaterialTheme.colorScheme.tertiary
            )

            Text(text = shelf.shelfDescription.uppercase(),
                modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                style = TextStyle(
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.W800
                ),
                color = MaterialTheme.colorScheme.tertiary
            )

            AddBookToShelf(index, shelf, navController)
            ShelfBookList(shelf)
        }
    }
}

@Composable
fun ShelfBookList(shelf: Shelf, modifier: Modifier = Modifier) {
    Box(Modifier.padding(10.dp)) {
        Column {
            Text(
                "Mijn Boeken:".uppercase(),
                style = TextStyle(fontSize = 25.sp),
                color = MaterialTheme.colorScheme.tertiary,
                fontWeight = FontWeight.W600,

            )

            Spacer(Modifier.height(10.dp))

            LazyColumn(
                modifier = Modifier.padding(horizontal = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(shelf.books) { book ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                MaterialTheme.colorScheme.primary,
                                RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = book.bookName.uppercase(),
                            style = TextStyle(fontSize = 18.sp),
                            color = MaterialTheme.colorScheme.background,
                            fontWeight = FontWeight.W400
                        )

                        IconButton(
                            onClick = { shelf.removeBook(book)}
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Remove,
                                contentDescription = "Remove book",
                                tint = MaterialTheme.colorScheme.background
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun AddBookToShelf(index: Int ,shelf: Shelf, navController: NavController, modifier: Modifier = Modifier){
    Row(
        Modifier.padding(20.dp)
    ) {
        Button(
            onClick = {
                navController.navigate("AddNewBook/$index")
            },
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.background
            ),
            modifier = Modifier.wrapContentSize()
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Choose book",
                modifier = Modifier
                    .size(30.dp)
                    .padding(end = 5.dp)
            )
            Text(
                text = "Eigen boek".uppercase(),
                style = TextStyle(
                    fontSize = 17.sp,
                    fontWeight = FontWeight.W800
                ),
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Button(
            onClick = {
                val shelfJson = Uri.encode(Gson().toJson(shelf))
                navController.navigate("Bookslist?shelfIndex=$index")
            },
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.background
            ),
            modifier = Modifier.wrapContentSize()
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Choose book",
                modifier = Modifier
                    .size(30.dp)
                    .padding(end = 5.dp)
            )
            Text(
                text = "Uit de lijst".uppercase(),
                style = TextStyle(
                    fontSize = 17.sp,
                    fontWeight = FontWeight.W800
                ),
            )
        }
    }
}

