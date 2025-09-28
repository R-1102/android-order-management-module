package com.example.lmdmypoolmyorder.screen.model

import com.example.lmdmypoolmyorder.domain.model.ActiveUser

data class AgentsState(
    val isLoading: Boolean = false,
    val agents: List<ActiveUser> = emptyList(),
    val error: String? = null,
    val currentUserId: String? = null,
)