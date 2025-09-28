package com.example.lmdmypoolmyorder.domain.model


sealed class RelativeTime {
    data object JustNow : RelativeTime()

    data class MinutesAgo(
        val minutes: Int,
    ) : RelativeTime()

    data class HoursAgo(
        val hours: Int,
    ) : RelativeTime()

    data class DaysAgo(
        val days: Int,
    ) : RelativeTime()

    data object Unknown : RelativeTime()
}

const val STATUS_ADDED = 1
const val STATUS_CONFIRMED = 2
const val CANCELLED_CODE = 3
const val STATUS_REASSIGNED = 4
const val STATUS_PICKUP = 5
const val STATUS_START_DELIVERY = 6
const val FAILED_CODE = 7
const val DONE_CODE = 8


data class OrderInfo(
    val id: String = "",
    val name: String = "",
    val orderNumber: String = "",
    val timeAgo: RelativeTime = RelativeTime.Unknown,
    val itemsCount: Int = 0,
    val distanceKm: Double = 0.0,
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val status: OrderStatus? = OrderStatus.ADDED,
    val price: String? = null,
    val customerPhone: String? = null,
    val details: String?,
    val customerId: String? = "",
    val assignedAgentId: String? = "",
)

enum class OrderStatus(
    val id: Int,
) {
    ADDED(STATUS_ADDED),
    CONFIRMED(STATUS_CONFIRMED),
    CANCELED(CANCELLED_CODE),
    REASSIGNED(STATUS_REASSIGNED),
    PICKUP(STATUS_PICKUP),
    START_DELIVERY(STATUS_START_DELIVERY),
    DELIVERY_FAILED(FAILED_CODE),
    DELIVERY_DONE(DONE_CODE),
    ;

    companion object {
        fun fromId(id: Int?): OrderStatus? = values().firstOrNull { it.id == id }
    }
}


