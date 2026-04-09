package com.example.mybookshelf.src
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import retrofit2.http.GET
import retrofit2.http.Query

import com.example.mybookshelf.Book
import com.google.firebase.appdistribution.gradle.ApiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface OpenLibraryApi {
    @GET("search.json")
    suspend fun fetchDefaultBooks(
        @Query("q") query: String,
        @Query("page") page: Int = 1
    ): SearchResponse
}

object RetrofitInstance {
    val api: OpenLibraryApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://openlibrary.org/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(OpenLibraryApi::class.java)
    }
}

data class OpenLibraryBook(
    val title: String?,
    val author_name: List<String>?,
    val first_publish_year: Int?,
    val publisher: List<String>?,
    val subject: List<String>?,
    val cover_edition_key: String?,
    val cover_id: Int?
)

data class SearchResponse(
    val docs: List<OpenLibraryBook>
)

class BookViewModel : ViewModel() {
    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books = _books.asStateFlow()
        fun fetchDefaultBooks(pages: Int = 3) {
            viewModelScope.launch {
                try {
                    val allBooks = mutableListOf<Book>()
                    for (page in 1..pages) {
                        val response = RetrofitInstance.api.fetchDefaultBooks("fiction", page)
                        val booksPage = response.docs.map { apiBook ->
                            Book(
                                bookName = apiBook.title ?: "Unknown",
                                bookAuteur = apiBook.author_name?.joinToString(", ") ?: "Unknown",
                                bookPublisher = apiBook.publisher?.firstOrNull() ?: "Unknown",
                                bookPublishDate = apiBook.first_publish_year?.toString() ?: "Unknown",
                                genre = apiBook.subject?.firstOrNull() ?: "Unknown",
                                description = "No description available",
                                coverUrl = "https://covers.openlibrary.org/b/oclc/28419896-S.jpg" /*if (apiBook.cover_id != null) {
                                    "https://covers.openlibrary.org/b/id/12547191-M.jpg"
                                } else {
                                    ""
                                }*/
                            )
                        }
                        allBooks.addAll(booksPage)
                    }
                    _books.value = allBooks

                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
}