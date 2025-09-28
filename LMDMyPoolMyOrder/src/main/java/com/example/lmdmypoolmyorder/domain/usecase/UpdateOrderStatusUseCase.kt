package com.example.lmdmypoolmyorder.domain.usecase

import com.example.lmdmypoolmyorder.domain.model.OrderInfo
import com.example.lmdmypoolmyorder.domain.repository.UpdateOrdersStatusRepository

class UpdateOrderStatusUseCase(
    private val repo: UpdateOrdersStatusRepository,
) {
    suspend operator fun invoke(
        orderId: String,
        statusId: Int,
        assignedAgentId: String? = null,
    ): OrderInfo = repo.updateOrderStatus(orderId, statusId, assignedAgentId)
}
