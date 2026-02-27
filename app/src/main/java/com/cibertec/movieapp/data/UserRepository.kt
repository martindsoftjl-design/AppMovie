package com.cibertec.movieapp.data

import com.cibertec.movieapp.data.local.User
import com.cibertec.movieapp.data.local.UserDao

class UserRepository(
    private val userDao: UserDao
) {

    suspend fun register(user: User) {
        userDao.insertUser(user)
    }

    suspend fun login(email: String, password: String): User? {
        return userDao.login(email, password)
    }

    suspend fun getUserByEmail(email: String) =
        userDao.getUserByEmail(email)
}