package com.cibertec.movieapp.ui.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.cibertec.movieapp.R
import com.cibertec.movieapp.data.MovieRepository
import com.cibertec.movieapp.data.local.AppDatabase
import com.cibertec.movieapp.databinding.FragmentHomeBinding
import com.cibertec.movieapp.networking.RetrofitClient
import kotlinx.coroutines.launch
import androidx.navigation.fragment.findNavController
class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var binding: FragmentHomeBinding

    private val viewModel: MovieViewModel by viewModels {
        val database = AppDatabase.getDatabase(requireContext())
        MovieViewModelFactory(
            MovieRepository(
                RetrofitClient.movieApi,
                database.favoriteDao()
            )
        )
    }

    private lateinit var adapter: MovieAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentHomeBinding.bind(view)

        setupRecycler()
        observeMovies()
        showUser()
        setupListeners()

        viewModel.loadMovies("c40dcd605106b673cb301756f7add31b")
    }

    private fun showUser() {
        val prefs = requireContext()
            .getSharedPreferences("session", android.content.Context.MODE_PRIVATE)

        binding.textUserEmail.text =
            prefs.getString("userEmail", "Usuario")
    }

    private fun setupListeners() {

        binding.buttonLogout.setOnClickListener {

            val prefs = requireContext()
                .getSharedPreferences("session", android.content.Context.MODE_PRIVATE)

            prefs.edit().clear().apply()

            findNavController().navigate(
                R.id.action_homeFragment_to_loginFragment
            )
        }
    }

    private fun setupRecycler() {

        adapter = MovieAdapter { movie ->

            val bundle = Bundle().apply {
                putInt("movieId", movie.id)
                putString("title", movie.title)
                putString("overview", movie.overview)
                putString("poster", movie.poster_path)
            }

            findNavController().navigate(
                R.id.action_homeFragment_to_detailFragment,
                bundle
            )
        }
        binding.buttonFavorites.setOnClickListener {
            findNavController().navigate(
                R.id.action_homeFragment_to_favoritesFragment
            )
        }

        binding.recyclerMovies.layoutManager =
            LinearLayoutManager(requireContext())

        binding.recyclerMovies.adapter = adapter
    }

    private fun observeMovies() {
        lifecycleScope.launch {
            viewModel.movies.collect {
                adapter.submitList(it)
            }
        }
    }
}