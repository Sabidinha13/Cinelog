package com.cinelog.app.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import com.cinelog.app.data.local.AppDatabase
import com.cinelog.app.data.local.MovieRepository
import com.cinelog.app.data.model.Movie
import kotlinx.coroutines.launch

/**
 * ViewModel - sobrevive a rotações de tela e mudanças de configuração.
 * Faz parte do ciclo de vida: criado na primeira vez e destruído só quando
 * a Activity/Fragment é finalizada permanentemente.
 */
class MovieViewModel(application: Application) : AndroidViewModel(application) {

    private val TAG = "MovieViewModel"

    private val repository: MovieRepository

    val allMovies: LiveData<List<Movie>>
    val watchedMovies: LiveData<List<Movie>>
    val favoriteMovies: LiveData<List<Movie>>
    val totalCount: LiveData<Int>
    val watchedCount: LiveData<Int>
    val averageRating: LiveData<Float>

    private val _searchQuery = MutableLiveData<String>("")

    lateinit var searchResults: LiveData<List<Movie>>

    private val _selectedTab = MutableLiveData(0)
    val selectedTab: LiveData<Int> = _selectedTab

    init {
        Log.d(TAG, "ViewModel criado - init block")

        val dao = AppDatabase.getDatabase(application).movieDao()
        repository = MovieRepository(dao)

        allMovies = repository.allMovies
        watchedMovies = repository.watchedMovies
        favoriteMovies = repository.favoriteMovies
        totalCount = repository.totalCount
        watchedCount = repository.watchedCount
        averageRating = repository.averageRating

        searchResults = _searchQuery.switchMap { query ->
            if (query.isBlank()) repository.allMovies
            else repository.searchMovies(query)
        }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSelectedTab(index: Int) {
        _selectedTab.value = index
    }

    fun insertMovie(movie: Movie) = viewModelScope.launch {
        Log.d(TAG, "Inserindo filme: ${movie.title}")
        repository.insert(movie)
    }

    fun updateMovie(movie: Movie) = viewModelScope.launch {
        Log.d(TAG, "Atualizando filme: ${movie.title}")
        repository.update(movie)
    }

    fun deleteMovie(movie: Movie) = viewModelScope.launch {
        Log.d(TAG, "Deletando filme: ${movie.title}")
        repository.delete(movie)
    }

    fun toggleWatched(movie: Movie) = viewModelScope.launch {
        repository.update(movie.copy(watched = !movie.watched))
    }

    fun toggleFavorite(movie: Movie) = viewModelScope.launch {
        repository.update(movie.copy(favorite = !movie.favorite))
    }

    fun updateRating(movie: Movie, rating: Float) = viewModelScope.launch {
        repository.update(movie.copy(myRating = rating, watched = true))
    }

    override fun onCleared() {
        super.onCleared()
        Log.d(TAG, "ViewModel destruído - onCleared()")
    }
}
