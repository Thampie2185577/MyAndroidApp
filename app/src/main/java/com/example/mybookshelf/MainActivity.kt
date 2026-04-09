package com.example.mybookshelf

import com.example.mybookshelf.crud.ShelfDetail
import ShelfForm
import ShelfList
import android.Manifest
import com.example.mybookshelf.crud.BookList
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mybookshelf.crud.BookForm
import com.example.mybookshelf.src.BookViewModel
import com.example.mybookshelf.ui.theme.MyBookShelfTheme

class MainActivity : ComponentActivity() {
    private val bookViewModel: BookViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyBookShelfTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MyApp(bookViewModel = bookViewModel)
                }
            }
        }
        bookViewModel.fetchDefaultBooks()
    }
}


@Composable
fun MyApp(
    bookViewModel: BookViewModel = viewModel(),
    libraryViewModel: LibraryViewModel = viewModel(),
    modifier: Modifier = Modifier
){
    RequestForPermissionOnStart()

    val shelves = libraryViewModel.shelves
    val navController = rememberNavController()
    val books by bookViewModel.books.collectAsState()

   Column() {
        Box(Modifier
            .background(MaterialTheme.colorScheme.primary)
            .fillMaxWidth()
            .padding(25.dp, end = 25.dp, top = 40.dp, bottom = 30.dp)){
           Text(
               "My Book shelf".uppercase(),
               Modifier.fillMaxWidth(),
               textAlign = TextAlign.Center,
               style = TextStyle(
                   fontSize = 50.sp,
                   fontFamily = FontFamily.Cursive
               ),
               color = MaterialTheme.colorScheme.background
           )
        }

        NavHost(
            navController = navController,
            startDestination = "MenuScreen"
        ) {
            composable("MenuScreen") {
                MenuScreen( navController,  Modifier.padding(top = 50.dp))
            }

            composable("UserShelves") {
                UserShelves(shelves, navController)
            }

            composable("AddNewBook/{shelfIndex}") {entry ->
                val index = entry.arguments?.getInt("shelfIndex") ?: 0
                val shelf = shelves[index]
               AddNewBook(index,shelf, navController)
            }

            composable(
                route = "Bookslist?shelfIndex={shelfIndex}",
                arguments = listOf(
                    navArgument("shelfIndex") {
                        type = NavType.IntType
                        defaultValue = -1
                    }
                )
            ) { entry ->
                val index = entry.arguments?.getInt("shelfIndex") ?: -1
                val shelf = if (index >= 0 && index < shelves.size) shelves[index] else null

                BooksList(
                    index = if (index == -1) null else index,
                    shelf = shelf,
                    booksList = books,
                    navController = navController
                )
            }

            composable ("AddNewShelf") {
                AddNewShelf(libraryViewModel, navController)
            }

            composable("shelfdetails/{shelfIndex}") { entry ->
                val index = entry.arguments?.getInt("shelfIndex") ?: 0
                val shelf = shelves[index]
                ShelfDetail(index, shelf, navController)
            }

            composable ("Settings") {
                AppSetting(navController)
            }
        }
    }
}

data class MenuItem(
    val title: String,
    val icon: ImageVector,
    val text: String
)
@Composable
fun MenuScreen(navController: NavController, modifier: Modifier = Modifier){
    val context = LocalContext.current

    val menuItems = listOf<MenuItem>(
        MenuItem("UserShelves", Icons.AutoMirrored.Outlined.List, "Mijn kasten"),
        MenuItem("AddNewShelf", Icons.Outlined.Add, "Nieuwe kast"),
        MenuItem("Bookslist", Icons.AutoMirrored.Outlined.List, "Boeken lijst"),
        MenuItem("Settings", Icons.Outlined.Settings, "Settings"),
        MenuItem("CloseApp", Icons.Outlined.Close, "Sluiten"),
    )

    Box(modifier = Modifier
        .fillMaxSize()
        .padding(30.dp)){

        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
            menuItems.chunked(2).forEach { rowItems ->
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(30.dp)

                ) {
                    rowItems.forEach { item ->
                        FilledIconButton(
                            onClick = {
                                        if (item.title == "CloseApp") { closeApp(context) }
                                        else {   navController.navigate(item.title) }
                                      },
                            modifier = Modifier.size(150.dp),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Column(
                                Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = "Add new book",
                                    modifier = Modifier.size(50.dp),
                                )
                                Text(
                                    item.text.uppercase(),
                                    textAlign = TextAlign.Center,
                                    style = TextStyle(fontSize = 20.sp, fontFamily = FontFamily.Cursive)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun AddNewShelf(viewModel: LibraryViewModel, navController: NavController,modifier: Modifier = Modifier,){
    Box(){
        Box(Modifier.padding(10.dp)){
            IconButton(
                onClick = {navController.navigate("MenuScreen")},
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

        ShelfForm(viewModel, modifier= Modifier.padding(30.dp))
    }
}

@Composable
fun AddNewBook(
    index: Int,
    shelf: Shelf,
    navController: NavController,
    modifier: Modifier = Modifier
){
    val scrollState = rememberScrollState()
    Box (Modifier.verticalScroll(scrollState))
    {
        Box(Modifier.padding(10.dp)) {
            IconButton(
                onClick = { navController.navigate("shelfdetails/$index") },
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

        BookForm(shelf, modifier = modifier.padding(10.dp))
    }
}

@Composable
fun UserShelves(shelves: List<Shelf>, navController: NavController, modifier: Modifier = Modifier){
    Box {
        Box(Modifier.padding(10.dp)) {
            IconButton(
                onClick = { navController.navigate("MenuScreen") },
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
        ShelfList(navController, shelves)
    }
}

@Composable
fun BooksList(
    index: Int?,
    shelf: Shelf?,
    booksList: List<Book>, navController:
    NavController, modifier: Modifier = Modifier
){

    Box {
        if(shelf != null){
            Box(Modifier.padding(10.dp)) {
                IconButton(
                    onClick = {   navController.navigate("shelfdetails/$index") },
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
        }
        else{
            Box(Modifier.padding(10.dp)) {
                IconButton(
                    onClick = { navController.navigate("MenuScreen") },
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
        }
        Spacer(Modifier.height(30.dp))
        BookList(shelf = shelf, books = booksList)
    }
}

@Composable
fun RequestForPermissionOnStart(){
    val context = LocalContext.current

    val storagePermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.READ_MEDIA_IMAGES
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            Toast.makeText(context, "Toegestaand!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, "Afgewezen!", Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(Unit) {
        if (ContextCompat.checkSelfPermission(context, storagePermission)
            != PackageManager.PERMISSION_GRANTED
        ) {
            permissionLauncher.launch(storagePermission)
        }
    }
}

@Composable
fun AppSetting(navController: NavController,modifier: Modifier = Modifier){
    Box(){
        Box(Modifier.padding(10.dp)) {
            IconButton(
                onClick = { navController.navigate("MenuScreen") },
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
    }
}


fun closeApp(context: Context) {
    if (context is Activity) {
        context.finishAffinity()
    }
}

@Preview(widthDp = 350, heightDp = 800)
@Composable
fun MyAppPreview(){
    MyBookShelfTheme() {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            MyApp()
        }
    }
}

