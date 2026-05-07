package com.cinelog.app.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.cinelog.app.databinding.FragmentWatchlistBinding
import com.cinelog.app.ui.MovieDetailActivity
import com.cinelog.app.ui.adapter.MovieListAdapter
import com.cinelog.app.ui.viewmodel.MovieViewModel

/**
 * FRAGMENT 3 - Watchlist (filmes não assistidos).
 * Usa um layout de lista (LinearLayoutManager) ao invés de grid.
 */
class WatchlistFragment : Fragment() {

    private val TAG = "WatchlistFragment"
    private var _binding: FragmentWatchlistBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MovieViewModel by activityViewModels()
    private lateinit var adapter: MovieListAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d(TAG, "onCreateView()")
        _binding = FragmentWatchlistBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = MovieListAdapter(
            onMovieClick = { movie ->
                val intent = Intent(requireContext(), MovieDetailActivity::class.java)
                intent.putExtra(MovieDetailActivity.EXTRA_MOVIE_ID, movie.id)
                startActivity(intent)
            },
            onWatchedClick = { movie ->
                viewModel.toggleWatched(movie)
            }
        )

        binding.recyclerViewWatchlist.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@WatchlistFragment.adapter
            setHasFixedSize(true)
        }

        // Mostra filmes NÃO assistidos
        viewModel.allMovies.observe(viewLifecycleOwner) { movies ->
            val unwatched = movies.filter { !it.watched }
            adapter.submitList(unwatched)
            binding.textEmptyWatchlist.visibility =
                if (unwatched.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
