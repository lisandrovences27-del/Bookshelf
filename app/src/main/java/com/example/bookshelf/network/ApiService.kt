package com.example.bookshelf.network

import com.example.bookshelf.data.QueryResponse
import com.example.bookshelf.data.Volume
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

private const val BASE_URL = "https://www.googleapis.com/books/v1/"

private val retrofit = Retrofit.Builder()
    .addConverterFactory(GsonConverterFactory.create())
    .baseUrl(BASE_URL)
    .build()

interface ApiService {
    @GET("volumes")
    suspend fun getBooks(@Query("q") query: String): QueryResponse

    @GET("volumes/{id}")
    suspend fun getBook(@Path("id") id: String): Volume
}

object BooksApi {
    val retrofitService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}
