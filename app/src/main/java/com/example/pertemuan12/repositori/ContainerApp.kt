package com.example.pertemuan12.repositori

import com.example.pertemuan12.apiservice.ServiceApiSiswa
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

class ContainerApp {
    // Setup Logging (Opsional, untuk melihat request/response di Logcat)
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    // Setup Serialization JSON
    private val json = Json { ignoreUnknownKeys = true }
    private val contentType = "application/json".toMediaType()

    private val retrofit = Retrofit.Builder()
        // Sesuaikan URL dengan folder umyTI
        .baseUrl("http://192.168.1.48/umyTI/")
        .client(okHttpClient)
        .addConverterFactory(json.asConverterFactory(contentType)) // Gunakan ini, bukan Gson
        .build()

    val serviceApiSiswa: ServiceApiSiswa = retrofit.create(ServiceApiSiswa::class.java)
    val repositoryDataSiswa: RepositoryDataSiswa = JaringanRepositoryDataSiswa(serviceApiSiswa)
}