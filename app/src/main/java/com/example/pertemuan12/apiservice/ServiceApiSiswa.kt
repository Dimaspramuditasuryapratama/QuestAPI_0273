package com.example.pertemuan12.apiservice

import com.example.pertemuan12.modeldata.DataSiswa
import retrofit2.http.GET

interface ServiceApiSiswa {
    // Sesuaikan hurufnya dengan nama file di folder umyTI
    @GET("bacateman.php")
    suspend fun getSiswa(): List<DataSiswa>

    }