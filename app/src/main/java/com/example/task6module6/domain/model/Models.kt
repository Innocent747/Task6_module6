package com.example.task6module6.domain.model

data class Prize(
    val id: Int,
    val year: Int,
    val category: String,
    val categoryFullName: String,
    val motivation: String,
    val prizeAmount: Long,
    val laureates: List<Laureate>
)

data class Laureate(
    val id: Int,
    val externalId: String,
    val fullName: String,
    val knownName: String,
    val portion: String,
    val motivation: String
)
