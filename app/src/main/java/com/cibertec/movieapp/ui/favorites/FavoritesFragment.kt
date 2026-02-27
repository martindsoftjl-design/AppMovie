package com.cibertec.movieapp.ui.favorites

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.cibertec.movieapp.R
import com.cibertec.movieapp.data.MovieRepository
import com.cibertec.movieapp.data.local.AppDatabase
import com.cibertec.movieapp.databinding.FragmentFavoritesBinding
import com.cibertec.movieapp.networking.RetrofitClient

class FavoritesFragment : Fragment(R.layout.fragment_favorites) {

    private lateinit var binding: FragmentFavoritesBinding
    private lateinit var adapter: FavoriteAdapter
    private lateinit var viewModel: FavoritesViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentFavoritesBinding.bind(view)

        val repository = MovieRepository(
            RetrofitClient.movieApi,
            AppDatabase.getDatabase(requireContext()).favoriteDao()
        )

        val factory = FavoritesViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[FavoritesViewModel::class.java]

        val prefs = requireContext()
            .getSharedPreferences("session", android.content.Context.MODE_PRIVATE)

        val userId = prefs.getInt("userId", -1)

        if (userId == -1) {
            findNavController().navigate(R.id.loginFragment)
            return
        }

        adapter = FavoriteAdapter(emptyList()) { movieId ->
            viewModel.deleteFavorite(movieId, userId)
        }

        binding.rvFavorites.layoutManager =
            LinearLayoutManager(requireContext())

        binding.rvFavorites.adapter = adapter

        viewModel.favorites.observe(viewLifecycleOwner) { list ->
            adapter.update(list)
            viewModel.favorites.observe(viewLifecycleOwner) { list ->
                adapter.update(list)

                if (list.isEmpty()) {
                    binding.layoutEmpty.visibility = View.VISIBLE
                    binding.rvFavorites.visibility = View.GONE
                } else {
                    binding.layoutEmpty.visibility = View.GONE
                    binding.rvFavorites.visibility = View.VISIBLE
                }
            }
        }

        viewModel.loadFavorites(userId)
    }
}