package com.eight.journal.domain.usecase

import com.eight.journal.domain.model.SetupTag
import com.eight.journal.domain.repository.SetupTagRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSetupTagsUseCase @Inject constructor(
    private val setupTagRepository: SetupTagRepository
) {
    operator fun invoke(): Flow<List<SetupTag>> = setupTagRepository.getActive()
}