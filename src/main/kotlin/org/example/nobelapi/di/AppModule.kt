package org.example.nobelapi.di

import org.example.nobelapi.data.database.DatabaseFactory
import org.example.nobelapi.data.datasource.NobelPrizeDataSource
import org.example.nobelapi.data.repository.*
import org.example.nobelapi.domain.repository.*
import org.example.nobelapi.domain.usecase.auth.LoginUseCase
import org.example.nobelapi.domain.usecase.prize.*
import org.example.nobelapi.domain.usecase.user.*
import kotlinx.coroutines.runBlocking

object AppModule {

    // Репозитории
    lateinit var userRepository: UserRepository
    lateinit var prizeRepository: PrizeRepository
    lateinit var userPrizeRepository: UserPrizeRepository

    // UseCase
    lateinit var loginUseCase: LoginUseCase
    lateinit var getAllPrizesUseCase: GetAllPrizesUseCase
    lateinit var getPrizeByYearAndCategoryUseCase: GetPrizeByYearAndCategoryUseCase
    lateinit var getLaureatesByPrizeUseCase: GetLaureatesByPrizeUseCase
    lateinit var addFavoritePrizeUseCase: AddFavoritePrizeUseCase
    lateinit var removeFavoritePrizeUseCase: RemoveFavoritePrizeUseCase
    lateinit var getUserProfileUseCase: GetUserProfileUseCase
    lateinit var getUserFavoritePrizesUseCase: GetUserFavoritePrizesUseCase

    fun init() {
        // Инициализация БД
        DatabaseFactory.init()

        // Репозитории
        userRepository = UserRepositoryImpl()
        prizeRepository = PrizeRepositoryImpl()
        userPrizeRepository = UserPrizeRepositoryImpl()

        // Загрузка данных из NobelPrizeDataSource в БД (первый запуск)
        runBlocking {
            loadInitialData()
        }

        // UseCase
        loginUseCase = LoginUseCase(userRepository)
        getAllPrizesUseCase = GetAllPrizesUseCase(prizeRepository)
        getPrizeByYearAndCategoryUseCase = GetPrizeByYearAndCategoryUseCase(prizeRepository)
        getLaureatesByPrizeUseCase = GetLaureatesByPrizeUseCase(prizeRepository)
        addFavoritePrizeUseCase = AddFavoritePrizeUseCase(userPrizeRepository, prizeRepository)
        removeFavoritePrizeUseCase = RemoveFavoritePrizeUseCase(userPrizeRepository)
        getUserProfileUseCase = GetUserProfileUseCase(userRepository)
        getUserFavoritePrizesUseCase = GetUserFavoritePrizesUseCase(userPrizeRepository)
    }

    private suspend fun loadInitialData() {
        val existingPrizes = prizeRepository.getAll()
        if (existingPrizes.isEmpty()) {
            val prizes = NobelPrizeDataSource.loadPrizes()
            prizeRepository.saveAll(prizes)
        }
    }
}