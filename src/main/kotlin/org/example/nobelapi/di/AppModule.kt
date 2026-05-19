package org.example.nobelapi.di

import org.example.nobelapi.data.datasource.NobelPrizeDataSource
import org.example.nobelapi.data.repository.NobelPrizeRepositoryImpl
import org.example.nobelapi.domain.repository.NobelPrizeRepository
import org.example.nobelapi.domain.usecase.*

object AppModule {
    lateinit var getAllPrizesUseCase: GetAllPrizesUseCase
        private set
    lateinit var getPrizeByYearAndCategoryUseCase: GetPrizeByYearAndCategoryUseCase
        private set
    lateinit var getLaureatesByPrizeUseCase: GetLaureatesByPrizeUseCase
        private set
    lateinit var loginUseCase: LoginUseCase
        private set

    fun init() {
        val repository: NobelPrizeRepository = NobelPrizeRepositoryImpl(NobelPrizeDataSource.loadPrizes())
        getAllPrizesUseCase = GetAllPrizesUseCase(repository)
        getPrizeByYearAndCategoryUseCase = GetPrizeByYearAndCategoryUseCase(repository)
        getLaureatesByPrizeUseCase = GetLaureatesByPrizeUseCase(repository)
        loginUseCase = LoginUseCase()
    }
}