package com.example.bookshelf.data

interface BooksRepository {
    suspend fun getBooks(query: String): List<Book>?
}