package com.example.lmdmypoolmyorder.screen.model

sealed class MyPoolLoadResult {
    data class Error(
        val throwable: Throwable,
    ) : MyPoolLoadResult()
}
