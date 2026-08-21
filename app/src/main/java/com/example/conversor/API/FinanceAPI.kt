package com.example.conversor.API
import com.example.conversor.model.FinanceResponse
import retrofit2.Call
import retrofit2.http.GET
interface FinanceAPI {
    @GET(value = "finance?key=d18b57f7")
    fun getCotacoes() : Call<FinanceResponse>
}