package com.fetrova.accounts.functions

import com.fetrova.accounts.service.IAccountsService
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.util.function.Consumer

@Configuration
class AccountsFunctions {

    val logger: Logger = LoggerFactory.getLogger(AccountsFunctions::class.java)

    @Bean
    fun updateCommunication(accountsService: IAccountsService): (Long) -> Unit = { accountNumber ->
        logger.info("Updating communciation status for the account number ${accountNumber}")
        accountsService.updateCommunicationStatus(accountNumber)
    }

}