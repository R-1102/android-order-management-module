package com.example.lmdmypoolmyorder.screen.model

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.MutableState
import androidx.compose.ui.unit.Dp
import androidx.navigation.NavController
import com.example.lmdmypoolmyorder.domain.model.OrderInfo
import com.example.lmdmypoolmyorder.screen.component.OrderActions
import com.example.lmdmypoolmyorder.screen.viewmodel.ActiveAgentsViewModel
import com.example.lmdmypoolmyorder.screen.viewmodel.OrdersStore
import com.example.lmdmypoolmyorder.screen.viewmodel.UpdateOrderStatusViewModel
import com.example.lmdmypoolmyorder.screen.viewmodel.myorder.MyOrdersViewModel
import com.example.lmdmypoolmyorder.screen.viewmodel.myorder.OrdersListErrorHandler
import com.example.lmdmypoolmyorder.screen.viewmodel.myorder.OrdersListPublisher
import com.example.lmdmypoolmyorder.screen.viewmodel.myorder.OrdersPager
import com.example.lmdmypoolmyorder.screen.viewmodel.myorder.OrdersThrottle
import com.example.lmdmypoolmyorder.screen.viewmodel.mypool.MyPoolViewModel
import com.ntg.core.location.location.domain.model.Coordinates
import com.ntg.core.location.location.domain.model.IMapStates


//MyPool
data class MapOverlayState(
    val isLoading: Boolean,
    val isLoadingMore: Boolean,
    val orders: List<OrderInfo>,
    val bottomPadding: Dp,
    val mapUi: MyOrdersPoolUiState,
    val mapStates: IMapStates,
)

data class MapOverlayCallbacks(
    val onBottomHeightMeasured: (Int) -> Unit,
    val onCenteredOrderChange: (OrderInfo, Int) -> Unit,
    val onOpenOrderDetails: (String) -> Unit,
    val onNearEnd: (Int) -> Unit,
)

//MyOrder
data class OrdersBodyDeps(
    val ordersVm: MyOrdersViewModel,
    val updateVm: UpdateOrderStatusViewModel,
    val agentsVm: ActiveAgentsViewModel,
    val listState: LazyListState,
    val snack: SnackbarHostState,
    val reassignOrderId: MutableState<String?>,
    val onOpenOrderDetails: (String) -> Unit,
)

data class WireDeps(
    val navController: NavController,
    val ordersVm: MyOrdersViewModel,
    val updateVm: UpdateOrderStatusViewModel,
    val agentsVm: ActiveAgentsViewModel,
    val poolVm: MyPoolViewModel,
    val listState: LazyListState,
    val snack: SnackbarHostState,
    val reassignOrderId: MutableState<String?>,
)

//OrderList
data class OrderListState(
    val orders: List<OrderInfo>,
    val listState: LazyListState,
    val isLoadingMore: Boolean,
    val updatingIds: Set<String>,
    val isRefreshing: Boolean,
    val endReached: Boolean,
)

data class OrderListCallbacks(
    val onReassignRequested: (String) -> Unit,
    val onDetails: (String) -> Unit,
    val onCall: (String) -> Unit,
    val onAction: (String, OrderActions) -> Unit,
    val onRefresh: () -> Unit,
    val onLoadMore: () -> Unit,
)

data class OrdersListControllerDeps(
    val store: OrdersStore,
    val pager: OrdersPager,
    val publisher: OrdersListPublisher,
    val errors: OrdersListErrorHandler,
    val throttle: OrdersThrottle,
)

data class MenuState(
    val expanded: Boolean,
    val onExpand: () -> Unit,
    val onDismiss: () -> Unit,
    val onPickUp: () -> Unit,
    val onCancel: () -> Unit,
    val onReassign: () -> Unit,
)

data class OrdersContentDeps(
    val updateVm: UpdateOrderStatusViewModel,
    val listState: LazyListState,
    val updatingIds: Set<String>,
)

data class OrdersContentCallbacks(
    val onOpenOrderDetails: (String) -> Unit,
    val onReassignRequested: (String) -> Unit,
)