package com.example.lmdmypoolmyorder.domain.usecase

import com.example.lmdmypoolmyorder.domain.repository.MyOrdersRepository
import com.example.lmdmypoolmyorder.screen.model.OrdersPage

class GetMyOrdersUseCase(
    private val repo: MyOrdersRepository,
) {
    suspend operator fun invoke(
        page: Int,
        limit: Int,
        bypassCache: Boolean = false,
        assignedAgentId: String? = null,
        userOrdersOnly: Boolean? = null,
    ): OrdersPage = repo.getOrders(page, limit, bypassCache, assignedAgentId, userOrdersOnly)
}
