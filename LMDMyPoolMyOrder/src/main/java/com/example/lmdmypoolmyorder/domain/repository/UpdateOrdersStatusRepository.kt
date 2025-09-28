package com.example.lmdmypoolmyorder.domain.repository

import com.example.lmdmypoolmyorder.domain.model.OrderInfo


interface UpdateOrdersStatusRepository {
    suspend fun updateOrderStatus(
        orderId: String,
        statusId: Int,
        assignedAgentId: String?,
    ): OrderInfo
}
