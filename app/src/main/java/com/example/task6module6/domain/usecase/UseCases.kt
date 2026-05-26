package com.example.task6module6.domain.usecase

import com.example.task6module6.domain.model.Prize
import com.example.task6module6.domain.repository.PrizeRepository
import javax.inject.Inject

class GetPrizesUseCase @Inject constructor(private val repo: PrizeRepository) {
    suspend operator fun invoke(year: Int? = null, category: String? = null,
                                limit: Int = 20, offset: Int = 0): List<Prize> =
        repo.getPrizes(year, category, limit, offset)
}

class GetPrizeByIdUseCase @Inject constructor(private val repo: PrizeRepository) {
    suspend operator fun invoke(id: Int): Prize = repo.getPrizeById(id)
}

class DeletePrizeUseCase @Inject constructor(private val repo: PrizeRepository) {
    suspend operator fun invoke(id: Int) = repo.deletePrize(id)
}

class GetCategoriesUseCase @Inject constructor(private val repo: PrizeRepository) {
    suspend operator fun invoke(): List<String> = repo.getCategories()
}
