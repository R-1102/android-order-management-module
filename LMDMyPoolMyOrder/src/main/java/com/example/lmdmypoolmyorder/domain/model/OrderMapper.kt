package com.example.lmdmypoolmyorder.domain.model

import com.ntg.core.location.location.domain.model.Coordinates
import com.ntg.core.location.location.domain.model.MapMarker

fun OrderStatus.toApiId(): Int =
    when (this) {
        OrderStatus.ADDED -> STATUS_ADDED
        OrderStatus.CONFIRMED -> STATUS_CONFIRMED
        OrderStatus.CANCELED -> CANCELLED_CODE
        OrderStatus.REASSIGNED -> STATUS_REASSIGNED
        OrderStatus.PICKUP -> STATUS_PICKUP
        OrderStatus.START_DELIVERY -> STATUS_START_DELIVERY
        OrderStatus.DELIVERY_FAILED -> FAILED_CODE
        OrderStatus.DELIVERY_DONE -> DONE_CODE
    }

fun OrderInfo.toMapMarker(): MapMarker =
    MapMarker(
        id = orderNumber,
        title = name,
        coordinates = Coordinates(lat, lng),
        distanceKm = distanceKm,
        snippet = orderNumber,
    )
