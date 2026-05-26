package com.example.task6module6.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PrizesResponseDto(
    @SerialName("prizes") val prizes: List<PrizeDto>,
    @SerialName("count") val count: Int
)

@Serializable
data class PrizeDto(
    @SerialName("id") val id: Int,
    @SerialName("year") val year: Int,
    @SerialName("category") val category: String,
    @SerialName("categoryFullName") val categoryFullName: String,
    @SerialName("motivation") val motivation: String,
    @SerialName("prizeAmount") val prizeAmount: Long,
    @SerialName("laureates") val laureates: List<LaureateDto>
)

@Serializable
data class LaureateDto(
    @SerialName("id") val id: Int,
    @SerialName("externalId") val externalId: String,
    @SerialName("fullName") val fullName: String,
    @SerialName("knownName") val knownName: String,
    @SerialName("portion") val portion: String,
    @SerialName("motivation") val motivation: String
)

@Serializable
data class CreatePrizeDto(
    @SerialName("year") val year: Int,
    @SerialName("category") val category: String,
    @SerialName("categoryFullName") val categoryFullName: String,
    @SerialName("motivation") val motivation: String = "",
    @SerialName("prizeAmount") val prizeAmount: Long = 0,
    @SerialName("dateAwarded") val dateAwarded: String = ""
)

@Serializable
data class CreateLaureateDto(
    @SerialName("externalId") val externalId: String,
    @SerialName("fullName") val fullName: String,
    @SerialName("knownName") val knownName: String,
    @SerialName("portion") val portion: String = "1",
    @SerialName("motivation") val motivation: String = ""
)
