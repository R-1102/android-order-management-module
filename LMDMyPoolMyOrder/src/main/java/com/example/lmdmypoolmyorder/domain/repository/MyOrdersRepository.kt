package com.example.lmdmypoolmyorder.domain.repository

import com.example.lmdmypoolmyorder.screen.model.OrdersPage

interface MyOrdersRepository {
    suspend fun getOrders(
        page: Int,
        limit: Int,
        bypassCache: Boolean,
        assignedAgentId: String? = null,
        userOrdersOnly: Boolean? = null,
    ): OrdersPage
}
