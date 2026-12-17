package com.rk.retailbankingapp.di

import com.rk.retailbankingapp.feature.auth.login.data.repository.AuthRepositoryImpl
import com.rk.retailbankingapp.feature.auth.login.domain.repository.AuthRepository
import com.rk.retailbankingapp.feature.main.home.data.repository.AccountRepositoryImpl
import com.rk.retailbankingapp.feature.main.home.data.repository.CustomerRepositoryImpl
import com.rk.retailbankingapp.feature.main.home.domain.repository.AccountRepository
import com.rk.retailbankingapp.feature.main.home.domain.repository.CustomerRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindsAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindsCustomerRepository(impl: CustomerRepositoryImpl): CustomerRepository

    @Binds
    @Singleton
    abstract fun bindsAccountRepository(impl: AccountRepositoryImpl): AccountRepository
}