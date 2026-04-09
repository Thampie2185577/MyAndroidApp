package com.example.mybookshelf.crud

import android.R
import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mybookshelf.Book
import com.example.mybookshelf.Shelf
import com.example.mybookshelf.ui.theme.LightBrown
import com.example.mybookshelf.ui.theme.MyBookShelfTheme
import kotlinx.coroutines.delay
import java.util.Calendar

@Composable
fun BookForm(shelf: Shelf, modifier: Modifier = Modifier){
    var bookName by remember { mutableStateOf("") }
    var bookDescription by remember { mutableStateOf("") }
    var bookGenre by remember { mutableStateOf("") }
    var bookAuteur by remember { mutableStateOf("") }
    var bookPublisher by remember { mutableStateOf("") }
    var bookPublishedDate by remember { mutableStateOf("") }

    var formValid by remember { mutableStateOf(true) }

    Column(
        modifier = modifier.padding(top = 30.dp)
    ) {
        Text(text = "Boek toevoegen".uppercase(),
            modifier = Modifier.fillMaxWidth(),
            style = TextStyle(
                fontSize = 25.sp,
                fontFamily = FontFamily.Cursive,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.W800
            ),
            color = MaterialTheme.colorScheme.tertiary
        )

        //All the fields of the form
        Spacer(modifier = Modifier.height(16.dp))
        BookNameField(bookName = bookName, onBookNameChange = {bookName = it})
        Spacer(modifier = Modifier.height(16.dp))
        BookDescriptionField (bookDescription = bookDescription, onBookDescription = {bookDescription = it})
        Spacer(modifier = Modifier.height(16.dp))
        BookGenreField (bookGenre = bookGenre, onBookGenre = {bookGenre = it})
        Spacer(modifier = Modifier.height(16.dp))
        BookAuteurField(bookAuteur = bookAuteur, onBookAuteur = {bookAuteur = it})
        Spacer(modifier = Modifier.height(16.dp))
        BookPublisherField(bookPublisher = bookPublisher, onBookPublisher = {bookPublisher = it} )
        Spacer(modifier = Modifier.height(16.dp))
        BookPublishDate( bookPublishedDate) { date -> bookPublishedDate = date }
        Spacer(modifier = Modifier.height(16.dp))

        if (!formValid) {
            Text("Alle velden moeten ingevuld zijn",
                color = Color.White,
                modifier = Modifier.background(Color.Red).padding(12.dp).fillMaxWidth(),
                textAlign = TextAlign.Center
            )
                LaunchedEffect(Unit) {
                    if (formValid == false) {
                        delay(3000L)
                        formValid = true
                    }
                }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick =
            {
                formValid = FormValidation(fields = listOf(bookName, bookDescription, bookGenre, bookAuteur, bookPublisher, bookPublishedDate));
                if(formValid){

                    shelf.addBook(
                        Book(bookName, bookDescription, bookGenre,bookAuteur, bookPublisher, bookPublishedDate, "")
                    )

                    bookName = ""
                    bookDescription = ""
                    bookAuteur = ""
                    bookPublisher = ""
                    bookPublishedDate = ""
                }
            },
            colors = ButtonDefaults.buttonColors(
                MaterialTheme.colorScheme.primary,
                MaterialTheme.colorScheme.onPrimary
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Boek opslaan".uppercase(),
                style = TextStyle(
                    fontSize = 17.sp,
                    fontWeight = FontWeight.W800
                ),
                modifier = Modifier.padding(10.dp)
            )
        }
    }
}

fun FormValidation(
    fields: List<String>
) : Boolean {
    return fields.all { it.isNotBlank() }
}


@Composable
fun BookNameField(
    bookName: String,
    onBookNameChange: (String) -> Unit){

    Text(
        text = "Boek naam:".uppercase(),
        style = TextStyle(
            fontSize = 17.sp,
            fontWeight = FontWeight.W800,
        ),
        color = MaterialTheme.colorScheme.tertiary,
        modifier = Modifier.padding(bottom = 10.dp)
    )
    TextField(
        value = bookName,
        singleLine = true,
        onValueChange = onBookNameChange,
        textStyle = TextStyle(fontSize = 16.sp),
        modifier = Modifier.fillMaxWidth()
            .border(2.dp,
                MaterialTheme.colorScheme.tertiary, RoundedCornerShape(5.dp)),
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        )
    )
}

@Composable
fun BookDescriptionField(
    bookDescription: String,
    onBookDescription: (String) -> Unit
){
    Text(
        text = "Boek beschrijving:".uppercase(),
        style = TextStyle(
            fontSize = 17.sp,
            fontWeight = FontWeight.W800
        ),
        color = MaterialTheme.colorScheme.tertiary,
        modifier = Modifier.padding(bottom = 10.dp)
    )
    TextField(
        value = bookDescription,
        singleLine = false,
        onValueChange = onBookDescription,
        textStyle = TextStyle(fontSize = 16.sp),
        modifier = Modifier.fillMaxWidth().height(120.dp)
            .border(2.dp,
                MaterialTheme.colorScheme.tertiary, RoundedCornerShape(5.dp)),
        shape = RoundedCornerShape(12.dp),
        maxLines = 5,
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        )
    )
}

@Composable
fun BookGenreField(
    bookGenre: String,
    onBookGenre: (String) -> Unit
){
    Text(
        text = "Boek genre:".uppercase(),
        style = TextStyle(
            fontSize = 17.sp,
            fontWeight = FontWeight.W800
        ),
        color = MaterialTheme.colorScheme.tertiary,
        modifier = Modifier.padding(bottom = 10.dp)
    )
    TextField(
        value = bookGenre,
        singleLine = false,
        onValueChange = onBookGenre,
        textStyle = TextStyle(fontSize = 16.sp),
        modifier = Modifier.fillMaxWidth()
            .border(2.dp,
                MaterialTheme.colorScheme.tertiary, RoundedCornerShape(5.dp)),
        shape = RoundedCornerShape(12.dp),
        maxLines = 5,
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        )
    )
}

@Composable
fun BookAuteurField(
    bookAuteur: String,
    onBookAuteur: (String) -> Unit
){
    Text(
        text = "Autheur naam:".uppercase(),
        style = TextStyle(
                fontSize = 17.sp,
                fontWeight = FontWeight.W800
        ),
        color = MaterialTheme.colorScheme.tertiary,
        modifier = Modifier.padding(bottom = 10.dp)
    )
        TextField(
            value = bookAuteur,
            singleLine = true,
            onValueChange = onBookAuteur,
            textStyle = TextStyle(fontSize = 16.sp),
            modifier = Modifier.fillMaxWidth()
                .border(2.dp,
                    MaterialTheme.colorScheme.tertiary, RoundedCornerShape(5.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
            )
        )
}


@Composable
fun BookPublisherField(
    bookPublisher: String,
    onBookPublisher: (String) -> Unit
){
    Text(
        text = "Publisher naam:".uppercase(),
        style = TextStyle(
            fontSize = 17.sp,
            fontWeight = FontWeight.W800
        ),
        color = MaterialTheme.colorScheme.tertiary,
        modifier = Modifier.padding(bottom = 10.dp)
    )
    TextField(
        value = bookPublisher,
        singleLine = true,
        onValueChange = onBookPublisher,
        textStyle = TextStyle(fontSize = 16.sp),
        modifier = Modifier.fillMaxWidth()
            .border(2.dp,
                MaterialTheme.colorScheme.tertiary, RoundedCornerShape(5.dp)),
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        )
    )
}

@Composable
fun BookPublishDate(
    bookDate : String,
    onBookDate: (String) -> Unit
){
    Row (
        modifier = Modifier.padding(top = 10.dp)
    ) {
        val context = LocalContext.current
        FilledIconButton(onClick =
            {
                val c = Calendar.getInstance()
                val year = c.get(Calendar.YEAR)
                val month = c.get(Calendar.MONTH)
                val day = c.get(Calendar.DAY_OF_MONTH)

                DatePickerDialog(
                    context,
                    { _, selectedYear, selectedMonth, selectedDay ->
                        val date = String.format("%02d-%02d-%04d", selectedDay, selectedMonth +1, selectedYear)
                        onBookDate(date)
                    },
                    year,
                    month,
                    day
                ).show()
            },
            modifier = Modifier.width(200.dp)
        ) {
            Row() {
                Icon(
                    imageVector = Icons.Filled.DateRange,
                    contentDescription = "Pick date",
                    modifier = Modifier.size(30.dp).padding(end = 10.dp),
                )
                Text(
                    text = "Publish datum",
                    style = TextStyle(
                        fontSize = 17.sp,
                        fontWeight = FontWeight.W800
                    ),
                    modifier = Modifier.offset(y = 5.dp)
                )
            }
        }

        Text(
            text = "Datum: " + if (!bookDate.isEmpty()) bookDate else "",
            modifier = Modifier.padding(start = 15.dp, top = 10.dp),
            color = MaterialTheme.colorScheme.tertiary,
            style = TextStyle(
                fontSize = 20.sp
            )
        )
    }
}



