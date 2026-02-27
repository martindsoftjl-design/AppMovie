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
import com.cibertec.movieapp.databinding.FragmentLoginBinding
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.launch

class LoginFragment : Fragment(R.layout.fragment_login) {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    private val viewModel: LoginViewModel by viewModels {
        val database = AppDatabase.getDatabase(requireContext())
        LoginViewModelFactory(
            UserRepository(database.userDao())
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentLoginBinding.bind(view)

        setupListeners()
        observeLogin()
    }



    private fun setupListeners() {
        binding.buttonLogin.setOnClickListener {
            val email = binding.editEmail.text.toString().trim()
            val password = binding.editPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.login(email, password)
        }

        binding.buttonRegister.setOnClickListener {
            findNavController().navigate(
                R.id.action_loginFragment_to_registerFragment
            )
        }
    }



    private fun observeLogin() {
        viewLifecycleOwner.lifecycleScope.launchWhenStarted {
            viewModel.loginEvent.collect { user ->

                if (user != null) {

                    val prefs = requireContext()
                        .getSharedPreferences("session", android.content.Context.MODE_PRIVATE)

                    prefs.edit()
                        .putInt("userId", user.id)
                        .putString("userEmail", user.email)
                        .apply()

                    findNavController().navigate(
                        R.id.action_loginFragment_to_homeFragment
                    )
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Credenciales incorrectas",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}