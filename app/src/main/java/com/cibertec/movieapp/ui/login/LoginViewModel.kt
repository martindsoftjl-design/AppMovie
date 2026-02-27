package com.cibertec.movieapp.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cibertec.movieapp.data.UserRepository
import com.cibertec.movieapp.data.local.User
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val repository: UserRepository
) : ViewModel() {

    private val _loginEvent = MutableSharedFlow<User?>()
    val loginEvent: SharedFlow<User?> = _loginEvent

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val user = repository.login(email, password)
            _loginEvent.emit(user)
        }
    }
}