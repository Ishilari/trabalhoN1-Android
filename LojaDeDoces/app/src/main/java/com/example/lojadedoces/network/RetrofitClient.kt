package com.example.lojadedoces.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

//  'object' para criar um Singleton. garantir para ter uma instancia cliente todo app
object RetrofitClient {
    private const val BASE_URL = "http://10.0.2.2:3000/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}

/*
coração da comunicação com backend > sabe o endereço do servidor (base_url)
usa o gson para saber como traduzir a resposta json
e usa a interface para saber quais pedidos pode fazer
 */