package com.example.lmdmypoolmyorder.data.api

import com.example.lmdmypoolmyorder.data.model.UpdateOrderStatusEnvelope
import com.example.lmdmypoolmyorder.data.model.UpdateOrderStatusRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface UpdatetOrdersStatusApi {
    @POST("update-order-status")
    suspend fun updateOrderStatus(
        @Body body: UpdateOrderStatusRequest,
    ): UpdateOrderStatusEnvelope
}
