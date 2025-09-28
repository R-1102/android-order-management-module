package com.example.lmdmypoolmyorder.screen.viewmodel

import com.example.lmdmypoolmyorder.domain.model.OrderInfo
import com.example.lmdmypoolmyorder.screen.model.MyOrdersUiState
import com.ntg.core.location.location.domain.model.Coordinates
import kotlinx.coroutines.flow.MutableStateFlow

class OrdersStore(
    val state: MutableStateFlow<MyOrdersUiState>,
    val currentUserId: MutableStateFlow<String?>,
    val deviceLocation: MutableStateFlow<Coordinates?>,
    val allOrders: MutableList<OrderInfo> = mutableListOf(),
) {
    var page: Int = 1
    var endReached: Boolean = false
}