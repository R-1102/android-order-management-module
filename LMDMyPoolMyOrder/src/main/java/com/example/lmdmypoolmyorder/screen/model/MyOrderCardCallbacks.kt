package com.example.lmdmypoolmyorder.screen.model

import com.example.lmdmypoolmyorder.screen.component.OrderActions


data class MyOrderCardCallbacks(
    val onDetails: () -> Unit,
    val onCall: () -> Unit,
    val onAction: (OrderActions) -> Unit,
    val onReassignRequested: () -> Unit,
)
