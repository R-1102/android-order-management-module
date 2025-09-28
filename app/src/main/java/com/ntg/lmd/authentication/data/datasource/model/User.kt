package com.ntg.lmd.authentication.data.datasource.model

import com.google.gson.annotations.SerializedName
import com.example.lmdmypoolmyorder.utils.User as StoreUser
import com.ntg.lmd.authentication.data.datasource.model.User as AuthUser

data class User(
    @SerializedName("id")
    val id: String?,
    @SerializedName("email")
    val email: String?,
    @SerializedName("full_name")
    val fullName: String?,
)

fun StoreUser.toAuthUser(): AuthUser =
    AuthUser(
        id = this.id,
        email = this.email,
        fullName = this.fullName,
    )
