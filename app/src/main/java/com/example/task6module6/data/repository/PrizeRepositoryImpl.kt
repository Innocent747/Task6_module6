package com.example.task6module6.data.repository

import com.example.task6module6.data.remote.api.MyServerApi
import com.example.task6module6.data.remote.dto.LaureateDto
import com.example.task6module6.data.remote.dto.PrizeDto
import com.example.task6module6.domain.model.Laureate
import com.example.task6module6.domain.model.Prize
import com.example.task6module6.domain.repository.PrizeRepository
import javax.inject.Inject

class PrizeRepositoryImpl @Inject constructor(
    private val api: MyServerApi
) : PrizeRepository {

    override suspend fun getPrizes(
        year: Int?, category: String?, limit: Int, offset: Int
    ): List<Prize> = api.getPrizes(year, category, limit, offset).prizes.map { it.toDomain() }

    override suspend fun getPrizeById(id: Int): Prize = api.getPrizeById(id).toDomain()

    override suspend fun deletePrize(id: Int) { api.deletePrize(id) }

    override suspend fun getCategories(): List<String> =
        api.getCategories()["categories"] ?: emptyList()

    override suspend fun getYears(): List<Int> =
        api.getYears()["years"] ?: emptyList()

    private fun PrizeDto.toDomain() = Prize(
        id = id, year = year, category = category,
        categoryFullName = categoryFullName, motivation = motivation,
        prizeAmount = prizeAmount,
        laureates = laureates.map { it.toDomain() }
    )

    private fun LaureateDto.toDomain() = Laureate(
        id = id, externalId = externalId, fullName = fullName,
        knownName = knownName, portion = portion, motivation = motivation
    )
}
