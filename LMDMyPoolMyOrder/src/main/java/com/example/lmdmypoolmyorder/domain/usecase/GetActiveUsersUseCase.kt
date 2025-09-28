package com.example.lmdmypoolmyorder.domain.usecase

import com.example.lmdmypoolmyorder.domain.model.ActiveUser
import com.example.lmdmypoolmyorder.domain.repository.UsersRepository


class GetActiveUsersUseCase(
    private val repo: UsersRepository,
) {
    suspend operator fun invoke(): Pair<List<ActiveUser>, String?> = repo.getActiveUsers()
}
