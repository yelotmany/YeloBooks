package com.example.yelobooks.di

import com.example.yelobooks.BuildConfig
import com.example.yelobooks.data.book.database.remote.api.BooksApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create
import javax.inject.Singleton

/**
 * Created by Youssef El Otmany on 20/06/2026.
 */

@Module @InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun json() = Json { ignoreUnknownKeys = true; coerceInputValues = true }

    @Provides @Singleton
    fun okHttp() = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val url = chain.request().url.newBuilder()
                .addQueryParameter("key", BuildConfig.BOOKS_API_KEY)
                .build()
            chain.proceed(chain.request().newBuilder().url(url).build())
        }
        .build()

    @Provides @Singleton
    fun retrofit(json: Json, client: OkHttpClient): Retrofit = Retrofit.Builder()
        .baseUrl("https://www.googleapis.com/books/v1/")
        .client(client)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    @Provides @Singleton fun booksApi(retrofit: Retrofit): BooksApi = retrofit.create()

    @Provides @Singleton
    fun ioDispatcher(): CoroutineDispatcher = Dispatchers.IO
}