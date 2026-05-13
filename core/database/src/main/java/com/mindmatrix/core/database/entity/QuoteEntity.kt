package com.mindmatrix.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Local Room entity for Project 62 (Kashta-Kala) furniture quotations.
 * Stored on-device so carpenters can access quotes offline.
 */
@Entity(tableName = "furniture_quotes")
data class QuoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val clientName: String,
    val furnitureType: String,
    val lengthCm: Double,
    val widthCm: Double,
    val heightCm: Double,
    val woodType: String,
    val woodPricePerSqFt: Double,
    val laborCost: Double,
    val totalWoodSqFt: Double,
    val estimatedCost: Double,
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false
)
