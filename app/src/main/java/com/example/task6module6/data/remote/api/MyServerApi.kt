package com.example.task6module6.data.remote.api

import com.example.task6module6.data.remote.dto.*
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.contentType
import javax.inject.Inject

class MyServerApi @Inject constructor(private val client: HttpClient) {

    // TODO: замени на IP твоего компьютера в локальной сети (или адрес Neon-сервера)
    // Для эмулятора 10.0.2.2 = localhost хост-машины
    // Для физического устройства — укажи IP компьютера, напр. http://192.168.1.100:8080
    companion object {
        const val BASE_URL = "http://10.0.2.2:8080"
    }

    suspend fun getPrizes(
        year: Int? = null,
        category: String? = null,
        limit: Int = 20,
        offset: Int = 0
    ): PrizesResponseDto {
        return client.get("$BASE_URL/api/prizes") {
            year?.let { parameter("year", it) }
            category?.let { parameter("category", it) }
            parameter("limit", limit)
            parameter("offset", offset)
        }.body()
    }

    suspend fun getPrizeById(id: Int): PrizeDto {
        return client.get("$BASE_URL/api/prizes/$id").body()
    }

    suspend fun createPrize(dto: CreatePrizeDto): Map<String, String> {
        return client.post("$BASE_URL/api/prizes") {
            contentType(ContentType.Application.Json)
            setBody(dto)
        }.body()
    }

    suspend fun updatePrize(id: Int, dto: CreatePrizeDto): Map<String, String> {
        return client.put("$BASE_URL/api/prizes/$id") {
            contentType(ContentType.Application.Json)
            setBody(dto)
        }.body()
    }

    suspend fun deletePrize(id: Int): Map<String, String> {
        return client.delete("$BASE_URL/api/prizes/$id").body()
    }

    suspend fun addLaureate(prizeId: Int, dto: CreateLaureateDto): Map<String, String> {
        return client.post("$BASE_URL/api/prizes/$prizeId/laureates") {
            contentType(ContentType.Application.Json)
            setBody(dto)
        }.body()
    }

    suspend fun getCategories(): Map<String, List<String>> {
        return client.get("$BASE_URL/api/categories").body()
    }

    suspend fun getYears(): Map<String, List<Int>> {
        return client.get("$BASE_URL/api/years").body()
    }
}
