package com.eight.journal.domain.usecase

import com.eight.journal.domain.model.Account
import com.eight.journal.domain.repository.AccountRepository
import javax.inject.Inject

class AddAccountUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {
    operator fun invoke(account: Account): Long = accountRepository.insert(account)
}