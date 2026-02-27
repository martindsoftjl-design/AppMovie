package com.cibertec.movieapp.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cibertec.movieapp.data.UserRepository
import com.cibertec.movieapp.data.local.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val repository: UserRepository
) : ViewModel() {

    private val _registerResult = MutableStateFlow<Boolean?>(null)
    val registerResult: StateFlow<Boolean?> = _registerResult

    fun register(email: String, password: String) {
        viewModelScope.launch {

            val existingUser = repository.getUserByEmail(email)

            if (existingUser != null) {
                _registerResult.value = false
            } else {
                repository.register(
                    User(
                        email = email,
                        password = password
                    )
                )
                _registerResult.value = true
            }
        }
    }
}