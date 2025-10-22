package com.example.lojadedoces.network

import com.example.lojadedoces.data.ApiResponse
import retrofit2.http.GET

interface ApiService {
    @GET("api/dados")
    suspend fun getDados(): ApiResponse
}



//diz ao retrofit p/requisição http get para a rota api/dados do serv
//define o que podms pedir