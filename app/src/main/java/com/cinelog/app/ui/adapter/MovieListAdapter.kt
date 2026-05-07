package com.cinelog.app.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.cinelog.app.R
import com.cinelog.app.data.model.Movie
import com.cinelog.app.databinding.ItemMovieListBinding

/**
 * Adapter para lista linear (Watchlist).
 * Cada item mostra mais detalhes (sinopse, diretor).
 */
class MovieListAdapter(
    private val onMovieClick: (Movie) -> Unit,
    private val onWatchedClick: (Movie) -> Unit
) : ListAdapter<Movie, MovieListAdapter.ListViewHolder>(DiffCallback()) {

    inner class ListViewHolder(
        private val binding: ItemMovieListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) {
            binding.textTitle.text = movie.title
            binding.textYear.text = "${movie.year} • ${movie.genre}"
            binding.textDirector.text = "Dir. ${movie.director}"
            binding.textSynopsis.text = movie.synopsis

            Glide.with(binding.root.context)
                .load(movie.posterUrl)
                .placeholder(R.drawable.ic_movie_placeholder)
                .error(R.drawable.ic_movie_placeholder)
                .centerCrop()
                .into(binding.imagePoster)

            binding.btnMarkWatched.text =
                if (movie.watched) "✓ Assistido" else "Marcar como assistido"
            binding.btnMarkWatched.alpha = if (movie.watched) 0.6f else 1f

            binding.root.setOnClickListener { onMovieClick(movie) }
            binding.btnMarkWatched.setOnClickListener { onWatchedClick(movie) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val binding = ItemMovieListBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Movie, newItem: Movie) = oldItem == newItem
    }
}
