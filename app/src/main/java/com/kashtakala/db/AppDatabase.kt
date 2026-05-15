package com.kashtakala.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.kashtakala.model.Design
import com.kashtakala.model.PortfolioItem
import com.kashtakala.model.Quote

/**
 * Room Database for Kashta-Kala app
 * Stores: Designs, Quotes, and Portfolio items
 */
@Database(
    entities = [Design::class, Quote::class, PortfolioItem::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun designDao(): DesignDao
    abstract fun quoteDao(): QuoteDao
    abstract fun portfolioDao(): PortfolioDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kashta_kala_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
