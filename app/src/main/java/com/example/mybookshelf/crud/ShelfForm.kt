import android.graphics.drawable.shapes.Shape
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mybookshelf.LibraryViewModel
import com.example.mybookshelf.Shelf
import kotlinx.coroutines.delay


@Composable
fun ShelfForm(viewModel: LibraryViewModel, modifier: Modifier = Modifier){
    var shelfName by remember { mutableStateOf("") }
    var shelfDescription by remember { mutableStateOf("") }
    var valid by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.padding(top = 30.dp)
    ) {
        Text(text = "Maak een kast".uppercase(),
            modifier = Modifier.fillMaxWidth(),
            style = TextStyle(
                fontSize = 25.sp,
                fontFamily = FontFamily.Cursive,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.W800
            ),
            color = MaterialTheme.colorScheme.tertiary
        )
        if (valid) {
            Box(
                Modifier.padding(top = 10.dp)
            ){
                Text("Een nieuwe kast".uppercase(),
                    color = Color.White,
                    modifier = Modifier.background(MaterialTheme.colorScheme.primary).padding(12.dp).fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                LaunchedEffect(Unit) {
                    if (valid == true) {
                        delay(3000L)
                        valid = false
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        ShelfNameField(shelfName, {shelfName = it})
        Spacer(modifier = Modifier.height(16.dp))
        ShelfDescriptionField(shelfDescription, {shelfDescription = it})
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if(shelfName != ""){
                    viewModel.addShelf(Shelf(shelfName, shelfDescription))
                    shelfName = ""
                    shelfDescription = ""
                    valid = true
                }
            },
            Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Kast opslaan".uppercase(),
                style = TextStyle(
                    fontSize = 17.sp,
                    fontWeight = FontWeight.W800
                ),
                modifier = Modifier.padding(10.dp)
            )
        }
    }
}


@Composable
fun ShelfNameField(
    shelfName: String,
    onShelfName: (String) -> Unit
){
    Text(
        text = "Kast naam:".uppercase(),
        style = TextStyle(
            fontSize = 17.sp,
            fontWeight = FontWeight.W800,
        ),
        color = MaterialTheme.colorScheme.tertiary,
        modifier = Modifier.padding(bottom = 10.dp)
    )
    TextField(
        value = shelfName,
        singleLine = true,
        onValueChange = onShelfName,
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
fun ShelfDescriptionField(
    shelfDescription: String,
    onSelfDescription: (String) -> Unit
){
    Text(
        text = "Kast beschrijving:".uppercase(),
        style = TextStyle(
            fontSize = 17.sp,
            fontWeight = FontWeight.W800,
        ),
        color = MaterialTheme.colorScheme.tertiary,
        modifier = Modifier.padding(bottom = 10.dp)
    )
    TextField(
        value = shelfDescription,
        singleLine = true,
        onValueChange = onSelfDescription,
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