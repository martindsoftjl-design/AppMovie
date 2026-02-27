package com.cibertec.movieapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FavoriteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movie: FavoriteMovie)

    @Query("SELECT * FROM favorites")
    suspend fun getAll(): List<FavoriteMovie>

    @Query("SELECT * FROM favorites WHERE userId = :userId")
    suspend fun getByUser(userId: Int): List<FavoriteMovie>

    @Query("DELETE FROM favorites WHERE movieId = :id AND userId = :userId")
    suspend fun delete(id: Int, userId: Int)

    @Query("SELECT COUNT(*) FROM favorites WHERE userId = :userId")
    suspend fun countFavoritesByUser(userId: Int): Int

    @Query("""
    SELECT EXISTS(
        SELECT 1 FROM favorites 
        WHERE userId = :userId AND movieId = :movieId
    )
""")
    suspend fun isFavorite(userId: Int, movieId: Int): Boolean


}