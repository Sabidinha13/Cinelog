package com.cinelog.app.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.*
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.cinelog.app.R
import com.cinelog.app.databinding.FragmentHomeBinding
import com.cinelog.app.ui.AddMovieActivity
import com.cinelog.app.ui.MovieDetailActivity
import com.cinelog.app.ui.adapter.MovieAdapter
import com.cinelog.app.ui.viewmodel.MovieViewModel

/**
 * FRAGMENT 1 - Catálogo de filmes (tela principal).
 * Um Fragment representa uma porção reutilizável da UI dentro de uma Activity.
 *
 * CICLO DE VIDA DO FRAGMENT:
 * onAttach      → Fragment associado à Activity
 * onCreate      → Fragment criado (sem View ainda)
 * onCreateView  → Cria e retorna a View do Fragment
 * onViewCreated → View criada, pode configurar UI aqui
 * onStart       → Fragment ficando visível
 * onResume      → Fragment em primeiro plano
 * onPause       → Fragment perdendo foco
 * onStop        → Fragment não visível
 * onDestroyView → View sendo destruída (mas Fragment ainda existe)
 * onDestroy     → Fragment sendo destruído
 * onDetach      → Fragment desassociado da Activity
 */
class HomeFragment : Fragment() {

    private val TAG = "HomeFragment_Lifecycle"
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    // activityViewModels() compartilha o ViewModel com outros Fragments da mesma Activity
    private val viewModel: MovieViewModel by activityViewModels()
    private lateinit var adapter: MovieAdapter

    // Filtro atual: "all", "watched", "favorites"
    private var currentFilter = "all"

    override fun onAttach(context: android.content.Context) {
        super.onAttach(context)
        Log.d(TAG, "onAttach() - Fragment associado à Activity")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - Fragment criado (sem View)")
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d(TAG, "onCreateView() - criando a View do Fragment")
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated() - View criada, configurando UI")

        setupRecyclerView()
        setupObservers()
        setupChips()
        setupFab()
        setupSearch()
    }

    private fun setupRecyclerView() {
        adapter = MovieAdapter(
            onMovieClick = { movie ->
                val intent = Intent(requireContext(), MovieDetailActivity::class.java)
                intent.putExtra(MovieDetailActivity.EXTRA_MOVIE_ID, movie.id)
                startActivity(intent)
            },
            onFavoriteClick = { movie ->
                viewModel.toggleFavorite(movie)
            }
        )

        // RecyclerView com GridLayoutManager (2 colunas)
        binding.recyclerViewMovies.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = this@HomeFragment.adapter
            setHasFixedSize(true)
        }
    }

    private fun setupObservers() {
        viewModel.allMovies.observe(viewLifecycleOwner) { movies ->
            if (currentFilter == "all") {
                adapter.submitList(movies)
                binding.textEmpty.visibility =
                    if (movies.isEmpty()) View.VISIBLE else View.GONE
            }
        }

        viewModel.watchedMovies.observe(viewLifecycleOwner) { movies ->
            if (currentFilter == "watched") {
                adapter.submitList(movies)
            }
        }

        viewModel.favoriteMovies.observe(viewLifecycleOwner) { movies ->
            if (currentFilter == "favorites") {
                adapter.submitList(movies)
            }
        }

        viewModel.searchResults.observe(viewLifecycleOwner) { movies ->
            if (binding.searchView.query?.isNotBlank() == true) {
                adapter.submitList(movies)
            }
        }
    }

    private fun setupChips() {
        binding.chipAll.setOnClickListener { applyFilter("all") }
        binding.chipWatched.setOnClickListener { applyFilter("watched") }
        binding.chipFavorites.setOnClickListener { applyFilter("favorites") }
        binding.chipAll.isChecked = true
    }

    private fun applyFilter(filter: String) {
        currentFilter = filter
        when (filter) {
            "all" -> viewModel.allMovies.value?.let { adapter.submitList(it) }
            "watched" -> viewModel.watchedMovies.value?.let { adapter.submitList(it) }
            "favorites" -> viewModel.favoriteMovies.value?.let { adapter.submitList(it) }
        }
    }

    private fun setupFab() {
        binding.fabAddMovie.setOnClickListener {
            startActivity(Intent(requireContext(), AddMovieActivity::class.java))
        }
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false
            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.setSearchQuery(newText ?: "")
                return true
            }
        })
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() - Fragment ficando visível")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() - Fragment em primeiro plano")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause() - Fragment perdendo foco")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop() - Fragment não visível")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d(TAG, "onDestroyView() - View sendo destruída (Fragment sobrevive)")
        _binding = null // evita memory leak
    }

    override fun onDetach() {
        super.onDetach()
        Log.d(TAG, "onDetach() - Fragment desassociado da Activity")
    }
}
