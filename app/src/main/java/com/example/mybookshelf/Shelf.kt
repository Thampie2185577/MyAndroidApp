package com.example.mybookshelf

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import kotlinx.serialization.Serializable


class Shelf(
    var shelfName: String,
    var shelfDescription: String,
) {
    val books: SnapshotStateList<Book> = mutableStateListOf()

    fun addBook(book : Book){
        books.add(book)
    }

    fun removeBook(book: Book) {
        books.remove(book)
    }
}

class LibraryViewModel : ViewModel() {
    val shelves = mutableStateListOf<Shelf>()
    fun addShelf(shelf: Shelf) {
        shelves.add(shelf)
    }
    fun removeShelf(shelf: Shelf) {
        shelves.remove(shelf)
    }
    fun addBookToShelf(shelf: Shelf, book: Book) {
        shelf.books.add(book)
    }
    fun removeBookFromShelf(shelf: Shelf, book: Book) {
        shelf.books.remove(book)
    }
}



