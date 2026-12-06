package com.eight.journal.di

import android.content.Context
import com.eight.journal.data.local.JournalDatabase
import com.eight.journal.data.local.dao.AccountDao
import com.eight.journal.data.local.dao.RuleDao
import com.eight.journal.data.local.dao.SettingsDao
import com.eight.journal.data.local.dao.SetupTagDao
import com.eight.journal.data.local.dao.TradeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): JournalDatabase {
        return JournalDatabase.getInstance(context)
    }

    @Provides
    fun provideTradeDao(database: JournalDatabase): TradeDao = database.tradeDao()

    @Provides
    fun provideAccountDao(database: JournalDatabase): AccountDao = database.accountDao()

    @Provides
    fun provideRuleDao(database: JournalDatabase): RuleDao = database.ruleDao()

    @Provides
    fun provideSetupTagDao(database: JournalDatabase): SetupTagDao = database.setupTagDao()

    @Provides
    fun provideSettingsDao(database: JournalDatabase): SettingsDao = database.settingsDao()
}