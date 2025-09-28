package com.example.lmdmypoolmyorder.domain.repository

import com.example.lmdmypoolmyorder.domain.model.ActiveUser

interface UsersRepository {
    suspend fun getActiveUsers(): Pair<List<ActiveUser>, String?>
}
