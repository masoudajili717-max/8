package com.eight.journal.domain.usecase

import com.eight.journal.domain.model.Rule
import com.eight.journal.domain.repository.RuleRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetRulesUseCase @Inject constructor(
    private val ruleRepository: RuleRepository
) {
    operator fun invoke(): Flow<List<Rule>> = ruleRepository.getActive()

    fun getAll(): Flow<List<Rule>> = ruleRepository.getAll()
}