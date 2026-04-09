package com.example.mybookshelf

data class Book(
    var bookName: String,
    var description: String = "No description available",
    var genre: String = "Unknown",
    var bookAuteur: String,
    var bookPublisher: String = "Unknown",
    var bookPublishDate: String = "Unknown",
    var coverUrl: String,
    var hasRead: Boolean = false,
)