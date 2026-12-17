package com.rk.retailbankingapp.feature.auth.login.di

import com.rk.retailbankingapp.feature.auth.login.data.repository.AuthRepositoryImpl
import com.rk.retailbankingapp.feature.auth.login.domain.repository.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AuthModule {

    @Binds
    @Singleton
    abstract fun bindsAuthRepository(impl: AuthRepositoryImpl): AuthRepository
}