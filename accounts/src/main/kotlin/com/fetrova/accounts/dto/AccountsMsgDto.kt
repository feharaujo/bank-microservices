package com.fetrova.accounts.dto

data class AccountsMsgDto(
    val accountNumber: Long,
    val name: String,
    val mobileNumber: String,
    val email: String
)
