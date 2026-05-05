package com.example.loginmvvm

interface UserLogInApi {
    suspend fun getAllUsers(): List<UserLogIn>
}