package com.example.bookshelf.data

import com.example.bookshelf.network.BooksApi

class NetworkBooksRepository : BooksRepository {
    override suspend fun getBooks(query: String): List<Book>? {
        return try {
            val queryResponse = BooksApi.retrofitService.getBooks(query)
            queryResponse.items.mapNotNull { item ->
                try {
                    val volume = BooksApi.retrofitService.getBook(item.id)
                    val thumbnailUrl = volume.volumeInfo.imageLinks?.thumbnail?.replace("http://", "https://")
                    thumbnailUrl?.let {
                        Book(
                            id = volume.id,
                            title = volume.volumeInfo.title,
                            thumbnailUrl = it
                        )
                    }
                } catch (e: Exception) {
                    // Log error or handle individual book fetch failure
                    null
                }
            }
        } catch (e: Exception) {
            // Log error or handle overall search failure
            null
        }
    }
}
