package com.example.bookshelf.data

/**
 * A class that represents the final book data to be used in the UI.
 */
data class Book(
    val id: String,
    val title: String,
    val thumbnailUrl: String
)

// --- Data classes for JSON parsing ---

/**
 * Represents the top-level response from the Google Books API search query.
 */
data class QueryResponse(
    val items: List<BookItem>
)

/**
 * Represents a book item as returned from a search query.
 * We're primarily interested in the 'id'.
 */
data class BookItem(
    val id: String
)

/**
 * Represents a single book volume resource. This is returned when
 * querying for a specific book by its ID.
 */
data class Volume(
    val id: String,
    val volumeInfo: VolumeInfo
)

/**
 * Contains the detailed information about a book.
 */
data class VolumeInfo(
    val title: String,
    val imageLinks: ImageLinks?
)

/**
 * Holds the URLs for the book's cover images.
 */
data class ImageLinks(
    val thumbnail: String?
)
