package com.example.lmdmypoolmyorder.domain.model

import com.example.lmdmypoolmyorder.data.model.ActiveUserDto

data class ActiveUser(
    val id: String,
    val name: String,
)

fun ActiveUserDto.toDomain() = ActiveUser(id = id, name = name)
