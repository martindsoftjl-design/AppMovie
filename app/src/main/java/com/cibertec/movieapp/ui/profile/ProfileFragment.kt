package com.cibertec.movieapp.ui.profile

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.cibertec.movieapp.R
import com.cibertec.movieapp.data.local.AppDatabase
import com.cibertec.movieapp.databinding.FragmentProfileBinding
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadUserInfo()
        setupLogout()
    }

    private fun loadUserInfo() {
        val prefs = requireContext()
            .getSharedPreferences("session", Context.MODE_PRIVATE)

        val userId = prefs.getInt("userId", -1)
        if (userId == -1) return

        lifecycleScope.launch {
            val db = AppDatabase.getDatabase(requireContext())

            val user = db.userDao().getUserById(userId)
            val favoritesCount = db.favoriteDao().countFavoritesByUser(userId)

            // No hay 'name', usamos email como título
            binding.tvName.text = user?.email ?: "Usuario"
            binding.tvEmail.text = user?.email
            binding.tvFavorites.text =
                getString(R.string.favorites_count, favoritesCount)
        }
    }

    private fun setupLogout() {
        binding.btnLogout.setOnClickListener {

            val prefs = requireContext()
                .getSharedPreferences("session", Context.MODE_PRIVATE)

            prefs.edit().clear().apply()

            findNavController().navigate(R.id.loginFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}