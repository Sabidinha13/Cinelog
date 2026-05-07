package com.cinelog.app.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.cinelog.app.R
import com.cinelog.app.data.model.Movie
import com.cinelog.app.databinding.ItemMovieGridBinding

/**
 * RECYCLERVIEW ADAPTER - adaptador para exibir a lista de filmes no RecyclerView (grid).
 *
 * Como funciona o RecyclerView:
 * - RecyclerView: componente que exibe listas longas de forma eficiente (recicla Views)
 * - Adapter: conecta os dados à RecyclerView, cria e preenche os ViewHolders
 * - ViewHolder: representa cada item visual da lista
 * - DiffUtil: calcula diferenças entre listas de forma eficiente (sem recriar tudo)
 *
 * ListAdapter usa DiffUtil automaticamente para atualizar apenas itens que mudaram.
 */
class MovieAdapter(
    private val onMovieClick: (Movie) -> Unit,
    private val onFavoriteClick: (Movie) -> Unit
) : ListAdapter<Movie, MovieAdapter.MovieViewHolder>(MovieDiffCallback()) {

    /**
     * ViewHolder - guarda as referências das Views de um item.
     * Evita chamadas repetidas a findViewById() (melhor performance).
     */
    inner class MovieViewHolder(
        private val binding: ItemMovieGridBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) {
            binding.textMovieTitle.text = movie.title
            binding.textMovieYear.text = movie.year.toString()
            binding.textMovieGenre.text = movie.genre

            // Nota do usuário
            if (movie.myRating > 0) {
                binding.ratingBar.rating = movie.myRating
                binding.ratingBar.visibility = android.view.View.VISIBLE
            } else {
                binding.ratingBar.visibility = android.view.View.GONE
            }

            // Ícone de favorito
            binding.btnFavorite.setImageResource(
                if (movie.favorite) R.drawable.ic_favorite_filled
                else R.drawable.ic_favorite_outline
            )

            // Badge "Assistido"
            binding.badgeWatched.visibility =
                if (movie.watched) android.view.View.VISIBLE else android.view.View.GONE

            // Carrega a imagem do poster com Glide
            if (movie.posterUrl.isNotBlank()) {
                Glide.with(binding.root.context)
                    .load(movie.posterUrl)
                    .placeholder(R.drawable.ic_movie_placeholder)
                    .error(R.drawable.ic_movie_placeholder)
                    .centerCrop()
                    .into(binding.imagePoster)
            } else {
                binding.imagePoster.setImageResource(R.drawable.ic_movie_placeholder)
            }

            binding.root.setOnClickListener { onMovieClick(movie) }
            binding.btnFavorite.setOnClickListener { onFavoriteClick(movie) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val binding = ItemMovieGridBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    /**
     * DiffCallback - define como comparar itens para atualizações eficientes.
     * areItemsTheSame: identifica se é o mesmo objeto (por ID)
     * areContentsTheSame: verifica se o conteúdo mudou
     */
    class MovieDiffCallback : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Movie, newItem: Movie) = oldItem == newItem
    }
}
