package com.cibertec.movieapp.networking

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.cibertec.movieapp.networking.MovieApi

object RetrofitClient {

    private const val BASE_URL = "https://api.themoviedb.org/3/"

    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val movieApi: MovieApi by lazy {
        retrofit.create(MovieApi::class.java)
    }
}