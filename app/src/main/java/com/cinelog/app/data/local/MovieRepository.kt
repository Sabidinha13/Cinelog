package com.cinelog.app.data.local

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.cinelog.app.data.model.Movie

/**
 * Repository - camada intermediária entre ViewModel e banco de dados.
 * Abstrai a origem dos dados (poderia ser API, banco local, cache etc.)
 */
class MovieRepository(private val dao: MovieDao) {

    val allMovies: LiveData<List<Movie>> = dao.getAllMovies().map { list ->
        list.map { it.toMovie() }
    }

    val watchedMovies: LiveData<List<Movie>> = dao.getWatchedMovies().map { list ->
        list.map { it.toMovie() }
    }

    val favoriteMovies: LiveData<List<Movie>> = dao.getFavoriteMovies().map { list ->
        list.map { it.toMovie() }
    }

    val totalCount: LiveData<Int> = dao.getTotalCount()
    val watchedCount: LiveData<Int> = dao.getWatchedCount()
    val averageRating: LiveData<Float> = dao.getAverageRating()

    fun searchMovies(query: String): LiveData<List<Movie>> =
        dao.searchMovies(query).map { list -> list.map { it.toMovie() } }

    suspend fun getMovieById(id: Long): Movie? =
        dao.getMovieById(id)?.toMovie()

    suspend fun insert(movie: Movie): Long =
        dao.insertMovie(MovieEntity.fromMovie(movie))

    suspend fun update(movie: Movie) =
        dao.updateMovie(MovieEntity.fromMovie(movie))

    suspend fun delete(movie: Movie) =
        dao.deleteMovie(MovieEntity.fromMovie(movie))

    suspend fun deleteById(id: Long) =
        dao.deleteMovieById(id)
}
