package com.example.lmdmypoolmyorder.data.api

import com.example.lmdmypoolmyorder.data.model.ActiveUsersEnvelope
import retrofit2.http.GET

interface GetUsersApi {
    @GET("get-all-users")
    suspend fun getActiveUsers(): ActiveUsersEnvelope
}
