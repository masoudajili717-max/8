package com.eight.journal.domain.usecase

import com.eight.journal.domain.model.Account
import com.eight.journal.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAccountsUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {
    operator fun invoke(): Flow<List<Account>> = accountRepository.getAll()

    fun getDefault(): Flow<Account?> = accountRepository.getDefault()
}