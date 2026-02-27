package com.cibertec.movieapp.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.cibertec.movieapp.databinding.ItemMovieBinding
import com.cibertec.movieapp.networking.Movie
import com.bumptech.glide.Glide

class MovieAdapter(
    private val onMovieClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    private var movieList: List<Movie> = emptyList()

    fun submitList(list: List<Movie>) {
        movieList = list
        notifyDataSetChanged()
    }

    inner class MovieViewHolder(private val binding: ItemMovieBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) {

            binding.textTitle.text = movie.title
            binding.textRating.text = movie.vote_average.toString()
            binding.textDate.text = movie.release_date

            val imageUrl = "https://image.tmdb.org/t/p/w500${movie.poster_path}"

            Glide.with(binding.root.context)
                .load(imageUrl)
                .into(binding.imagePoster)

            // CLICK
            binding.root.setOnClickListener {
                onMovieClick(movie)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val binding = ItemMovieBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MovieViewHolder(binding)
    }

    override fun getItemCount(): Int = movieList.size

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(movieList[position])
    }
}