package com.cibertec.movieapp.ui.detail

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.cibertec.movieapp.R
import com.cibertec.movieapp.data.local.AppDatabase
import com.cibertec.movieapp.data.local.FavoriteMovie
import com.cibertec.movieapp.databinding.FragmentDetailBinding
import kotlinx.coroutines.launch

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private var titleArg: String? = null
    private var overviewArg: String? = null
    private var posterArg: String? = null
    private var movieId: Int = 0
    companion object {

        fun newInstance(
            title: String,
            overview: String,
            posterPath: String
        ): DetailFragment {

            val fragment = DetailFragment()
            val args = Bundle()

            args.putString("title", title)
            args.putString("overview", overview)
            args.putString("poster", posterPath)

            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //  Recibir datos

        movieId = arguments?.getInt("movieId") ?: 0
        titleArg = arguments?.getString("title")
        overviewArg = arguments?.getString("overview")
        posterArg = arguments?.getString("poster")

        // 🎬 Mostrar datos
        binding.textTitle.text = titleArg
        binding.textOverview.text = overviewArg

        Glide.with(requireContext())
            .load("https://image.tmdb.org/t/p/w500$posterArg")
            .into(binding.imagePoster)



        setupListeners()
    }

    private fun setupListeners() {
        binding.buttonFavorite.setOnClickListener {
            saveFavorite()
        }
    }

    private fun saveFavorite() {

        val prefs = requireContext()
            .getSharedPreferences("session", Context.MODE_PRIVATE)

        val userId = prefs.getInt("userId", -1)

        if (userId == -1) {
            Toast.makeText(requireContext(), "Usuario no válido", Toast.LENGTH_SHORT).show()
            return
        }

        val movie = FavoriteMovie(
            userId = userId,
            movieId = movieId,
            title = titleArg ?: "",
            posterPath = posterArg ?: "",
            overview = overviewArg ?: ""
        )

        lifecycleScope.launch {
            val db = AppDatabase.getDatabase(requireContext())

            val exists = db.favoriteDao().isFavorite(userId, movieId)

            if (exists) {

                Toast.makeText(
                    requireContext(),
                    "Ya está en favoritos",
                    Toast.LENGTH_SHORT
                ).show()

                binding.buttonFavorite.text = "En favoritos"

                binding.buttonFavorite.setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.ic_favorite,  // start
                    0,
                    0,
                    0
                )

            } else {

                db.favoriteDao().insert(movie)

                binding.buttonFavorite.text = "Agregado"

                binding.buttonFavorite.setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.ic_check,     // start
                    0,
                    0,
                    0
                )

                Toast.makeText(
                    requireContext(),
                    "Agregado a favoritos",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }



    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}