package com.ntg.lmd.mainscreen.domain.mapper

/*
import com.example.lmdmypoolmyorder.domain.model.OrderInfo
import com.example.lmdmypoolmyorder.domain.model.OrderStatus
import com.example.lmdmypoolmyorder.domain.model.STATUS_ADDED
import com.example.lmdmypoolmyorder.domain.model.STATUS_CONFIRMED
import com.example.lmdmypoolmyorder.domain.model.STATUS_PICKUP
import com.example.lmdmypoolmyorder.domain.model.STATUS_REASSIGNED
import com.example.lmdmypoolmyorder.domain.model.STATUS_START_DELIVERY
import com.ntg.core.location.location.domain.model.Coordinates
import com.ntg.core.location.location.domain.model.MapMarker
import com.ntg.lmd.order.domain.model.OrderStatusCode

fun OrderStatus.toApiId(): Int =
    when (this) {
        OrderStatus.ADDED -> STATUS_ADDED
        OrderStatus.CONFIRMED -> STATUS_CONFIRMED
        OrderStatus.CANCELED -> OrderStatusCode.CANCELLED.code
        OrderStatus.REASSIGNED -> STATUS_REASSIGNED
        OrderStatus.PICKUP -> STATUS_PICKUP
        OrderStatus.START_DELIVERY -> STATUS_START_DELIVERY
        OrderStatus.DELIVERY_FAILED -> OrderStatusCode.FAILED.code
        OrderStatus.DELIVERY_DONE -> OrderStatusCode.DONE.code
    }

fun OrderInfo.toMapMarker(): MapMarker =
    MapMarker(
        id = orderNumber,
        title = name,
        coordinates = Coordinates(lat, lng),
        distanceKm = distanceKm,
        snippet = orderNumber,
    )
*/
