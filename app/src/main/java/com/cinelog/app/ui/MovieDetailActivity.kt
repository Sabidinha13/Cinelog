package com.cinelog.app.ui

import android.os.Bundle
import android.util.Log
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.cinelog.app.R
import com.cinelog.app.databinding.ActivityMovieDetailBinding
import com.cinelog.app.ui.viewmodel.MovieViewModel
import kotlinx.coroutines.launch

class MovieDetailActivity : AppCompatActivity() {

    private val TAG = "MovieDetailActivity"
    private lateinit var binding: ActivityMovieDetailBinding
    private lateinit var viewModel: MovieViewModel
    private var movieId: Long = -1

    companion object {
        const val EXTRA_MOVIE_ID = "extra_movie_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - DetailActivity criada")

        binding = ActivityMovieDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        viewModel = ViewModelProvider(this)[MovieViewModel::class.java]

        movieId = intent.getLongExtra(EXTRA_MOVIE_ID, -1)
        if (movieId == -1L) {
            finish()
            return
        }

        loadMovieDetails()
    }

    private fun loadMovieDetails() {
        lifecycleScope.launch {
            val movie = viewModel.allMovies.value?.find { it.id == movieId }
                ?: run {
                    // Observa até o LiveData carregar
                    viewModel.allMovies.observe(this@MovieDetailActivity) { movies ->
                        val found = movies.find { it.id == movieId } ?: return@observe

                        binding.toolbar.title = found.title
                        binding.collapsingToolbar.title = found.title
                        binding.textTitle.text = found.title
                        binding.textYear.text = found.year.toString()
                        binding.textGenre.text = found.genre
                        binding.textDirector.text = "Direção: ${found.director}"
                        binding.textSynopsis.text = found.synopsis
                        binding.ratingBar.rating = found.myRating

                        binding.btnFavorite.text =
                            if (found.favorite) "❤ Favorito" else "♡ Favoritar"
                        binding.btnWatched.text =
                            if (found.watched) "✓ Assistido" else "Marcar como assistido"

                        Glide.with(this@MovieDetailActivity)
                            .load(found.posterUrl)
                            .placeholder(R.drawable.ic_movie_placeholder)
                            .into(binding.imagePosterDetail)

                        binding.btnFavorite.setOnClickListener {
                            viewModel.toggleFavorite(found)
                            Toast.makeText(
                                this@MovieDetailActivity,
                                if (!found.favorite) "Adicionado aos favoritos!" else "Removido dos favoritos",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        binding.btnWatched.setOnClickListener {
                            viewModel.toggleWatched(found)
                            Toast.makeText(
                                this@MovieDetailActivity,
                                if (!found.watched) "Marcado como assistido!" else "Desmarcado",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        binding.ratingBar.setOnRatingBarChangeListener { _, rating, fromUser ->
                            if (fromUser) {
                                viewModel.updateRating(found, rating)
                                Toast.makeText(
                                    this@MovieDetailActivity,
                                    "Nota ${rating}/5 salva!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }

                        binding.btnDelete.setOnClickListener {
                            viewModel.deleteMovie(found)
                            Toast.makeText(this@MovieDetailActivity, "Filme removido", Toast.LENGTH_SHORT).show()
                            finish()
                        }
                    }
                    return@launch
                }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy() - DetailActivity destruída")
    }
}
