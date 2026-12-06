package com.eight.journal.di

import com.eight.journal.data.export.CsvExporter
import com.eight.journal.data.repository.AccountRepositoryImpl
import com.eight.journal.data.repository.RuleRepositoryImpl
import com.eight.journal.data.repository.SettingsRepositoryImpl
import com.eight.journal.data.repository.SetupTagRepositoryImpl
import com.eight.journal.data.repository.TradeRepositoryImpl
import com.eight.journal.domain.repository.AccountRepository
import com.eight.journal.domain.repository.RuleRepository
import com.eight.journal.domain.repository.SettingsRepository
import com.eight.journal.domain.repository.SetupTagRepository
import com.eight.journal.domain.repository.TradeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideTradeRepository(impl: TradeRepositoryImpl): TradeRepository = impl

    @Provides
    @Singleton
    fun provideAccountRepository(impl: AccountRepositoryImpl): AccountRepository = impl

    @Provides
    @Singleton
    fun provideRuleRepository(impl: RuleRepositoryImpl): RuleRepository = impl

    @Provides
    @Singleton
    fun provideSetupTagRepository(impl: SetupTagRepositoryImpl): SetupTagRepository = impl

    @Provides
    @Singleton
    fun provideSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository = impl

    @Provides
    @Singleton
    fun provideCsvExporter(csvExporter: CsvExporter): CsvExporter = csvExporter
}