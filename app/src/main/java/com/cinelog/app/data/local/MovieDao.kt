package com.cinelog.app.data.local

import androidx.lifecycle.LiveData
import androidx.room.*

/**
 * DAO (Data Access Object) - interface que define as operações no banco Room.
 * Room gera automaticamente a implementação em tempo de compilação.
 */
@Dao
interface MovieDao {

    @Query("SELECT * FROM movies ORDER BY added_at DESC")
    fun getAllMovies(): LiveData<List<MovieEntity>>

    @Query("SELECT * FROM movies WHERE watched = 1 ORDER BY added_at DESC")
    fun getWatchedMovies(): LiveData<List<MovieEntity>>

    @Query("SELECT * FROM movies WHERE favorite = 1 ORDER BY added_at DESC")
    fun getFavoriteMovies(): LiveData<List<MovieEntity>>

    @Query("SELECT * FROM movies WHERE id = :id")
    suspend fun getMovieById(id: Long): MovieEntity?

    @Query("SELECT * FROM movies WHERE title LIKE '%' || :query || '%' OR director LIKE '%' || :query || '%'")
    fun searchMovies(query: String): LiveData<List<MovieEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovie(movie: MovieEntity): Long

    @Update
    suspend fun updateMovie(movie: MovieEntity)

    @Delete
    suspend fun deleteMovie(movie: MovieEntity)

    @Query("DELETE FROM movies WHERE id = :id")
    suspend fun deleteMovieById(id: Long)

    @Query("SELECT COUNT(*) FROM movies")
    fun getTotalCount(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM movies WHERE watched = 1")
    fun getWatchedCount(): LiveData<Int>

    @Query("SELECT AVG(my_rating) FROM movies WHERE my_rating > 0")
    fun getAverageRating(): LiveData<Float>
}
