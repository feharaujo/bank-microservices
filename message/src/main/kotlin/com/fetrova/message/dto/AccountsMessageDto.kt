package com.fetrova.message.dto

data class AccountsMessageDto(
    val accountNumber: Long,
    val name: String,
    val email: String,
    val mobileNumber: String
)
