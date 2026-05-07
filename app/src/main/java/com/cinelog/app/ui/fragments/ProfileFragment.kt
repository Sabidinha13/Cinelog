package com.cinelog.app.ui.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.cinelog.app.databinding.FragmentProfileBinding
import com.cinelog.app.ui.viewmodel.MovieViewModel
import java.util.Locale

/**
 * FRAGMENT 2 - Perfil e estatísticas do usuário (estilo Letterboxd).
 * Demonstra outro uso de Fragment com dados compartilhados via ViewModel.
 */
class ProfileFragment : Fragment() {

    private val TAG = "ProfileFragment_Lifecycle"
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MovieViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d(TAG, "onCreateView()")
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated() - configurando estatísticas")

        setupObservers()
    }

    private fun setupObservers() {
        viewModel.totalCount.observe(viewLifecycleOwner) { count ->
            binding.textTotalMovies.text = count?.toString() ?: "0"
        }

        viewModel.watchedCount.observe(viewLifecycleOwner) { count ->
            binding.textWatchedMovies.text = count?.toString() ?: "0"
        }

        viewModel.averageRating.observe(viewLifecycleOwner) { avg ->
            val rating = avg ?: 0f
            binding.textAverageRating.text = String.format(Locale.getDefault(), "%.1f", rating)
            binding.ratingBarProfile.rating = rating
        }

        viewModel.favoriteMovies.observe(viewLifecycleOwner) { movies ->
            binding.textFavoriteCount.text = movies.size.toString()
        }

        viewModel.allMovies.observe(viewLifecycleOwner) { movies ->
            // Gênero mais assistido
            val topGenre = movies
                .filter { it.watched }
                .flatMap { it.genre.split("/").map { g -> g.trim() } }
                .groupingBy { it }
                .eachCount()
                .maxByOrNull { it.value }
                ?.key ?: "—"
            binding.textTopGenre.text = topGenre

            // Diretor favorito
            val topDirector = movies
                .filter { it.watched }
                .groupingBy { it.director }
                .eachCount()
                .maxByOrNull { it.value }
                ?.key ?: "—"
            binding.textTopDirector.text = topDirector
        }
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() - ProfileFragment em primeiro plano")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d(TAG, "onDestroyView() - View do ProfileFragment destruída")
        _binding = null
    }
}
