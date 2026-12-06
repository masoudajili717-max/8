package com.eight.journal.di

import com.eight.journal.domain.usecase.AddAccountUseCase
import com.eight.journal.domain.usecase.AddRuleUseCase
import com.eight.journal.domain.usecase.AddTradeUseCase
import com.eight.journal.domain.usecase.CalculateStatsUseCase
import com.eight.journal.domain.usecase.DeleteTradeUseCase
import com.eight.journal.domain.usecase.ExportTradesUseCase
import com.eight.journal.domain.usecase.GetAccountsUseCase
import com.eight.journal.domain.usecase.GetRulesUseCase
import com.eight.journal.domain.usecase.GetSettingsUseCase
import com.eight.journal.domain.usecase.GetTradesUseCase
import com.eight.journal.domain.usecase.UpdateRuleUseCase
import com.eight.journal.domain.usecase.UpdateSettingsUseCase
import com.eight.journal.domain.usecase.UpdateTradeUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetTradesUseCase(useCase: GetTradesUseCase): GetTradesUseCase = useCase

    @Provides
    @Singleton
    fun provideAddTradeUseCase(useCase: AddTradeUseCase): AddTradeUseCase = useCase

    @Provides
    @Singleton
    fun provideUpdateTradeUseCase(useCase: UpdateTradeUseCase): UpdateTradeUseCase = useCase

    @Provides
    @Singleton
    fun provideDeleteTradeUseCase(useCase: DeleteTradeUseCase): DeleteTradeUseCase = useCase

    @Provides
    @Singleton
    fun provideGetAccountsUseCase(useCase: GetAccountsUseCase): GetAccountsUseCase = useCase

    @Provides
    @Singleton
    fun provideAddAccountUseCase(useCase: AddAccountUseCase): AddAccountUseCase = useCase

    @Provides
    @Singleton
    fun provideGetRulesUseCase(useCase: GetRulesUseCase): GetRulesUseCase = useCase

    @Provides
    @Singleton
    fun provideAddRuleUseCase(useCase: AddRuleUseCase): AddRuleUseCase = useCase

    @Provides
    @Singleton
    fun provideUpdateRuleUseCase(useCase: UpdateRuleUseCase): UpdateRuleUseCase = useCase

    @Provides
    @Singleton
    fun provideGetSettingsUseCase(useCase: GetSettingsUseCase): GetSettingsUseCase = useCase

    @Provides
    @Singleton
    fun provideUpdateSettingsUseCase(useCase: UpdateSettingsUseCase): UpdateSettingsUseCase = useCase

    @Provides
    @Singleton
    fun provideExportTradesUseCase(useCase: ExportTradesUseCase): ExportTradesUseCase = useCase

    @Provides
    @Singleton
    fun provideCalculateStatsUseCase(useCase: CalculateStatsUseCase): CalculateStatsUseCase = useCase
}