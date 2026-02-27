package com.cibertec.movieapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "favorites",
    primaryKeys = ["userId", "movieId"]
)
data class FavoriteMovie(
    val userId: Int,
    val movieId: Int,
    val title: String,
    val posterPath: String,
    val overview: String
)