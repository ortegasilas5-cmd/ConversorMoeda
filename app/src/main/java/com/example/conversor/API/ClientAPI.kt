package com.example.conversor.API

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ClientAPI {
    private const val BASE_URL ="https://api.hgbrasil.com/"
    val api: FinanceAPI by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()).build()
            .create(FinanceAPI::class.java)

    }


}