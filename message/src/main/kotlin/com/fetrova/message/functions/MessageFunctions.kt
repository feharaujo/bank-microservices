package com.fetrova.message.functions

import com.fetrova.message.dto.AccountsMessageDto
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class MessageFunctions {

    val logger = LoggerFactory.getLogger(MessageFunctions::class.java)

    @Bean
    fun email(): (AccountsMessageDto) -> AccountsMessageDto = { accountsDto ->
        logger.info("Sending email with details to ${accountsDto.email}")
        accountsDto
    }

    @Bean
    fun sms(): (AccountsMessageDto) -> Long = { accountsDto ->
        logger.info("Sending SMS with details to ${accountsDto.mobileNumber}")
        accountsDto.accountNumber
    }

}