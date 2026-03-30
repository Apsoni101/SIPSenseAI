package com.aps.sipsenseai.core.network

import com.aps.sipsenseai.BuildConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Qualifier
import javax.inject.Singleton

// -------------------- QUALIFIERS --------------------

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MfApi

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AiApi

// -------------------- MODULE --------------------

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    // -------------------- COMMON --------------------

    @Provides
    @Singleton
    fun provideLogging(): HttpLoggingInterceptor =
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

    // -------------------- INTERCEPTORS --------------------

    @Provides
    @Singleton
    @AiApi
    fun provideAiHeadersInterceptor(): Interceptor = Interceptor { chain ->
        val request = chain.request().newBuilder()
            .addHeader("Content-Type", "application/json")
            .addHeader("x-rapidapi-host", "open-ai21.p.rapidapi.com")
            .addHeader("x-rapidapi-key", BuildConfig.RAPID_API_KEY)
            .build()
        chain.proceed(request)
    }

    // -------------------- OKHTTP --------------------

    @Provides
    @Singleton
    @MfApi
    fun provideMfOkHttp(
        logging: HttpLoggingInterceptor
    ): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(logging.apply {
                level = HttpLoggingInterceptor.Level.BASIC
            })
            .build()

    @Provides
    @Singleton
    @AiApi
    fun provideAiOkHttp(
        logging: HttpLoggingInterceptor,
        @AiApi headerInterceptor: Interceptor
    ): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(headerInterceptor)
            .addInterceptor(logging)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()

    // -------------------- RETROFIT --------------------

    @Provides
    @Singleton
    @MfApi
    fun provideMfRetrofit(@MfApi client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://api.mfapi.in/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    @AiApi
    fun provideAiRetrofit(@AiApi client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://open-ai21.p.rapidapi.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    // -------------------- SERVICES --------------------

    @Provides
    @Singleton
    fun provideMfApiService(@MfApi retrofit: Retrofit): MfApiService =
        retrofit.create(MfApiService::class.java)

    @Provides
    @Singleton
    fun provideAiApiService(@AiApi retrofit: Retrofit): AiApiService =
        retrofit.create(AiApiService::class.java)
}