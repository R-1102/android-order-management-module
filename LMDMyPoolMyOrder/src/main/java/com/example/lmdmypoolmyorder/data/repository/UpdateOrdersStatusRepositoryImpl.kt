package com.example.lmdmypoolmyorder.data.repository

import com.example.lmdmypoolmyorder.data.api.UpdatetOrdersStatusApi
import com.example.lmdmypoolmyorder.data.model.UpdateOrderStatusRequest
import com.example.lmdmypoolmyorder.data.model.UpdatedOrderData
import com.example.lmdmypoolmyorder.domain.model.OrderInfo
import com.example.lmdmypoolmyorder.domain.model.OrderStatus.Companion.fromId
import com.example.lmdmypoolmyorder.domain.model.RelativeTime
import com.example.lmdmypoolmyorder.domain.repository.UpdateOrdersStatusRepository


class UpdateOrdersStatusRepositoryImpl(
    private val api: UpdatetOrdersStatusApi,
) : UpdateOrdersStatusRepository {
    override suspend fun updateOrderStatus(
        orderId: String,
        statusId: Int,
        assignedAgentId: String?,
    ): OrderInfo {
        val req = buildRequest(orderId, statusId, assignedAgentId)
        android.util.Log.d("OrderAction", "POST body = $req") // will print the data class
        val env = api.updateOrderStatus(req)
        require(env.success) { env.message ?: "Failed to update order status" }
        return mapToOrderInfo(env.data, orderId, assignedAgentId)
    }

    private fun buildRequest(
        orderId: String,
        statusId: Int,
        assignedAgentId: String?,
    ) = UpdateOrderStatusRequest(
        orderId = orderId,
        statusId = statusId,
        assignedAgentId = assignedAgentId,
    )

    private fun mapToOrderInfo(
        d: UpdatedOrderData?,
        fallbackOrderId: String,
        fallbackAssigned: String?,
    ): OrderInfo =
        OrderInfo(
            id = d?.orderId ?: fallbackOrderId,
            name = d?.customerName.orEmpty(),
            orderNumber = d?.orderNumber.orEmpty(),
            timeAgo = RelativeTime.JustNow,
            itemsCount = 0,
            distanceKm = 0.0,
            lat = 0.0,
            lng = 0.0,
            status = fromId(d?.statusId),
            price = "---",
            customerPhone = null,
            details = d?.address,
            customerId = null,
            assignedAgentId = d?.assignedAgentId ?: fallbackAssigned,
        )
}
