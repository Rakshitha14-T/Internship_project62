package com.mindmatrix.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mindmatrix.core.database.dao.QuoteDao
import com.mindmatrix.core.database.entity.QuoteEntity

@Database(
    entities = [QuoteEntity::class],
    version = 1,
    exportSchema = true
)
abstract class MindMatrixDatabase : RoomDatabase() {
    abstract fun quoteDao(): QuoteDao

    companion object {
        const val DATABASE_NAME = "mindmatrix_db"
    }
}
