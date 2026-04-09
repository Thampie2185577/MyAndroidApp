package com.example.mybookshelf.crud
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mybookshelf.Book
import com.example.mybookshelf.Shelf

@Composable
fun BookList(shelf: Shelf?, books: List<Book>, modifier: Modifier = Modifier){
    Column(
        modifier = modifier.padding(top = 30.dp)
    ) {
        Text(text = "Boeken lijst".uppercase(),
            modifier = Modifier.fillMaxWidth(),
            style = TextStyle(
                fontSize = 25.sp,
                fontFamily = FontFamily.Cursive,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.W800
            ),
            color = MaterialTheme.colorScheme.tertiary
        )
        LazyColumn(
            modifier.padding(30.dp)
        ) {
            items(books) { book ->
                Column ( modifier.fillMaxWidth()) {
                    var showCase by remember { mutableStateOf(false) }
                    Button( {
                        showCase = !showCase
                    },
                        modifier.fillMaxWidth().height(60.dp)
                            .padding(top = 5.dp), shape = RoundedCornerShape(4.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = book.bookName.uppercase(),
                                textAlign = TextAlign.Start,
                                style = TextStyle(fontSize = 15.sp)
                            )
                            Spacer(modifier = Modifier.width(20.dp))
                            if (shelf != null) {
                                IconButton(
                                    onClick = { shelf.addBook(book) },
                                    modifier = Modifier.size(36.dp) // even size
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Add,
                                        contentDescription = "Add Book",
                                        tint = Color.White
                                    )
                                }
                            }

                        }
                    }

                    if(showCase){
                        BookDetails(book)
                    }
                }
            }
        }
    }
}

@Composable
fun  BookDetails(book: Book, modifer: Modifier = Modifier){

    val details = remember {
        mutableStateMapOf(
            "naam:" to book.bookName,
            "beschrijving:" to book.description,
            "auteur:" to book.bookAuteur,
            "publish datum:" to book.bookPublishDate,
        )
    }
    Box(
        Modifier.fillMaxWidth()
            .padding(start = 1.dp, end = 1.dp)
            .background(MaterialTheme.colorScheme.tertiary, shape = RoundedCornerShape(4.dp))
    ) {
        Column(Modifier.padding(5.dp)) {
            details.forEach { entry ->
                Row() {
                    Text(text = "${entry.key}".uppercase(),
                        color = MaterialTheme.colorScheme.background,
                        fontWeight = FontWeight.W800,
                        style = TextStyle(fontSize = 15.sp))
                    Spacer(Modifier.width(5.dp))
                    Text(text = "${entry.value}",
                        color = MaterialTheme.colorScheme.background,
                        style = TextStyle(fontSize = 18.sp))
                }
            }
        }
    }
}

