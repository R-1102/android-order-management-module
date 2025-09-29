package com.example.lmdmypoolmyorder.di

import com.example.auth.utils.SecureUserStore
import com.example.lmdmypoolmyorder.data.api.GetUsersApi
import com.example.lmdmypoolmyorder.data.api.OrdersApi
import com.example.lmdmypoolmyorder.data.api.UpdatetOrdersStatusApi
import com.example.lmdmypoolmyorder.data.repository.MyOrdersRepositoryImpl
import com.example.lmdmypoolmyorder.data.repository.UpdateOrdersStatusRepositoryImpl
import com.example.lmdmypoolmyorder.data.repository.UsersRepositoryImpl
import com.example.lmdmypoolmyorder.domain.repository.MyOrdersRepository
import com.example.lmdmypoolmyorder.domain.repository.UpdateOrdersStatusRepository
import com.example.lmdmypoolmyorder.domain.repository.UsersRepository
import com.example.lmdmypoolmyorder.domain.usecase.GetActiveUsersUseCase
import com.example.lmdmypoolmyorder.domain.usecase.GetMyOrdersUseCase
import com.example.lmdmypoolmyorder.domain.usecase.UpdateOrderStatusUseCase
import com.example.lmdmypoolmyorder.screen.viewmodel.ActiveAgentsViewModel
import com.example.lmdmypoolmyorder.screen.viewmodel.UpdateOrderStatusViewModel
import com.example.lmdmypoolmyorder.screen.viewmodel.myorder.MyOrdersViewModel
import com.example.lmdmypoolmyorder.screen.viewmodel.mypool.MyPoolViewModel
import com.ntg.core.location.location.domain.usecase.ComputeDistancesUseCase
import com.ntg.network.core.RetrofitFactory
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val networkModule = module {
    factory<OrdersApi> { RetrofitFactory.createAuthed(OrdersApi::class.java) }
    factory<UpdatetOrdersStatusApi> { RetrofitFactory.createAuthed(UpdatetOrdersStatusApi::class.java) }
    factory<GetUsersApi> { RetrofitFactory.createAuthed(GetUsersApi::class.java) }
}

val MyOrderMyPoolModule =
    module {
        single { SecureUserStore(get()) }

        // Repos
        single<MyOrdersRepository> { MyOrdersRepositoryImpl(get()) }
        single<UpdateOrdersStatusRepository> { UpdateOrdersStatusRepositoryImpl(get()) }
        single<UsersRepository> { UsersRepositoryImpl(get()) }

        // UseCases
        factory { GetMyOrdersUseCase(get()) }
        factory { UpdateOrderStatusUseCase(get()) }
        factory { GetActiveUsersUseCase(get()) }
        factory { ComputeDistancesUseCase() }

        // ViewModels
        viewModel {
            MyOrdersViewModel(
                get(),
                get(),
                get(),
            )
        }
        viewModel<MyPoolViewModel> {
            MyPoolViewModel(
                get(),
                get(),
            )
        }
        viewModel {
            UpdateOrderStatusViewModel(
                get(),
                get(),
            )
        }
        viewModel { ActiveAgentsViewModel(get()) }
    }