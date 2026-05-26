package com.example.task6module6.domain.repository

import com.example.task6module6.domain.model.Prize

interface PrizeRepository {
    suspend fun getPrizes(year: Int? = null, category: String? = null,
                          limit: Int = 20, offset: Int = 0): List<Prize>
    suspend fun getPrizeById(id: Int): Prize
    suspend fun deletePrize(id: Int)
    suspend fun getCategories(): List<String>
    suspend fun getYears(): List<Int>
}
