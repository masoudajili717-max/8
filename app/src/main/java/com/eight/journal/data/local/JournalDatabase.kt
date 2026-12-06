package com.eight.journal.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.eight.journal.data.local.converter.DateTimeConverter
import com.eight.journal.data.local.converter.LocaleConverter
import com.eight.journal.data.local.converter.MentalStateConverter
import com.eight.journal.data.local.converter.RuleAdherenceConverter
import com.eight.journal.data.local.converter.ThemeModeConverter
import com.eight.journal.data.local.converter.TradeDirectionConverter
import com.eight.journal.data.local.converter.TradeResultConverter
import com.eight.journal.data.local.dao.AccountDao
import com.eight.journal.data.local.dao.RuleDao
import com.eight.journal.data.local.dao.SettingsDao
import com.eight.journal.data.local.dao.SetupTagDao
import com.eight.journal.data.local.dao.TradeDao
import com.eight.journal.data.local.entity.AccountEntity
import com.eight.journal.data.local.entity.RuleEntity
import com.eight.journal.data.local.entity.SettingsEntity
import com.eight.journal.data.local.entity.SetupTagEntity
import com.eight.journal.data.local.entity.TradeEntity

@Database(
    entities = [
        TradeEntity::class,
        AccountEntity::class,
        RuleEntity::class,
        SetupTagEntity::class,
        SettingsEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(
    DateTimeConverter::class,
    TradeDirectionConverter::class,
    TradeResultConverter::class,
    MentalStateConverter::class,
    RuleAdherenceConverter::class,
    ThemeModeConverter::class,
    LocaleConverter::class
)
abstract class JournalDatabase : RoomDatabase() {
    abstract fun tradeDao(): TradeDao
    abstract fun accountDao(): AccountDao
    abstract fun ruleDao(): RuleDao
    abstract fun setupTagDao(): SetupTagDao
    abstract fun settingsDao(): SettingsDao

    companion object {
        @Volatile
        private var INSTANCE: JournalDatabase? = null

        fun getInstance(context: Context): JournalDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    JournalDatabase::class.java,
                    "eight_journal.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}