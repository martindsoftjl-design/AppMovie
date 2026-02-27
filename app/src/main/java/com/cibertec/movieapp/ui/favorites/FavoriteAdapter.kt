package com.cibertec.movieapp.ui.favorites

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.cibertec.movieapp.data.local.FavoriteMovie
import com.cibertec.movieapp.databinding.ItemFavoriteMovieBinding

class FavoriteAdapter(
    private var list: List<FavoriteMovie>,
    private val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<FavoriteAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemFavoriteMovieBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFavoriteMovieBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val movie = list[position]

        holder.binding.tvTitle.text = movie.title
        holder.binding.tvOverview.text = movie.overview

        Glide.with(holder.itemView.context)
            .load("https://image.tmdb.org/t/p/w500${movie.posterPath}")
            .into(holder.binding.imgPoster)

        holder.binding.btnDelete.setOnClickListener {
            onDelete(movie.movieId)
        }
    }

    fun update(newList: List<FavoriteMovie>) {
        list = newList
        notifyDataSetChanged()
    }
}