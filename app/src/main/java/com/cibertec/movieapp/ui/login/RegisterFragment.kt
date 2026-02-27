package com.cibertec.movieapp.ui.login

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.cibertec.movieapp.R
import com.cibertec.movieapp.data.UserRepository
import com.cibertec.movieapp.data.local.AppDatabase
import com.cibertec.movieapp.databinding.FragmentRegisterBinding
import kotlinx.coroutines.launch

class RegisterFragment : Fragment(R.layout.fragment_register) {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RegisterViewModel by viewModels {
        val database = AppDatabase.getDatabase(requireContext())
        RegisterViewModelFactory(
            UserRepository(database.userDao())
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentRegisterBinding.bind(view)

        setupListeners()
        observeRegister()
    }

    private fun setupListeners() {
        binding.buttonRegister.setOnClickListener {

            val email = binding.editEmail.text.toString().trim()
            val password = binding.editPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.register(email, password)
        }
    }

    private fun observeRegister() {
        lifecycleScope.launch {
            viewModel.registerResult.collect { success ->
                when (success) {
                    true -> {
                        Toast.makeText(requireContext(), "Usuario registrado", Toast.LENGTH_SHORT).show()
                        parentFragmentManager.popBackStack()
                    }
                    false -> {
                        Toast.makeText(requireContext(), "El correo ya existe", Toast.LENGTH_SHORT).show()
                    }
                    null -> {}
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}