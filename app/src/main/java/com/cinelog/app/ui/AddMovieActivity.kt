package com.cinelog.app.ui

import android.os.Bundle
import android.util.Log
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.cinelog.app.data.model.Movie
import com.cinelog.app.databinding.ActivityAddMovieBinding
import com.cinelog.app.ui.viewmodel.MovieViewModel

class AddMovieActivity : AppCompatActivity() {

    private val TAG = "AddMovieActivity"
    private lateinit var binding: ActivityAddMovieBinding
    private lateinit var viewModel: MovieViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate()")

        binding = ActivityAddMovieBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Adicionar Filme"

        viewModel = ViewModelProvider(this)[MovieViewModel::class.java]

        binding.btnSaveMovie.setOnClickListener { saveMovie() }
    }

    private fun saveMovie() {
        val title = binding.editTitle.text.toString().trim()
        val yearStr = binding.editYear.text.toString().trim()
        val genre = binding.editGenre.text.toString().trim()
        val director = binding.editDirector.text.toString().trim()
        val synopsis = binding.editSynopsis.text.toString().trim()
        val posterUrl = binding.editPosterUrl.text.toString().trim()

        if (title.isEmpty()) {
            binding.editTitle.error = "Título obrigatório"
            return
        }
        val year = yearStr.toIntOrNull() ?: 2024
        val rating = binding.ratingBarAdd.rating
        val watched = binding.switchWatched.isChecked

        val movie = Movie(
            title = title,
            year = year,
            genre = genre.ifEmpty { "Sem categoria" },
            director = director.ifEmpty { "Desconhecido" },
            synopsis = synopsis,
            posterUrl = posterUrl,
            myRating = rating,
            watched = watched
        )

        viewModel.insertMovie(movie)
        Log.d(TAG, "Filme salvo: $title")
        Toast.makeText(this, "\"$title\" adicionado!", Toast.LENGTH_SHORT).show()
        finish()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
