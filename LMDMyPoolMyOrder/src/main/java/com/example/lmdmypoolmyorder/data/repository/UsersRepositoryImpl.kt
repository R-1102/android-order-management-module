package com.example.lmdmypoolmyorder.data.repository

import com.example.lmdmypoolmyorder.data.api.GetUsersApi
import com.example.lmdmypoolmyorder.domain.model.ActiveUser
import com.example.lmdmypoolmyorder.domain.model.toDomain
import com.example.lmdmypoolmyorder.domain.repository.UsersRepository


class UsersRepositoryImpl(
    private val api: GetUsersApi,
) : UsersRepository {
    override suspend fun getActiveUsers(): Pair<List<ActiveUser>, String?> {
        val env = api.getActiveUsers()
        if (!env.success) error("Failed to load users")
        val list = env.data?.map { it.toDomain() } ?: emptyList()
        return list to env.currentUserId
    }
}