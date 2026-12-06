package com.eight.journal.domain.usecase

import com.eight.journal.domain.model.Rule
import com.eight.journal.domain.repository.RuleRepository
import javax.inject.Inject

class UpdateRuleUseCase @Inject constructor(
    private val ruleRepository: RuleRepository
) {
    operator fun invoke(rule: Rule) = ruleRepository.update(rule)
}