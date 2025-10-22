package com.example.lojadedoces.data

import java.util.Date

data class Compra(
    val produtoNome: String = "",
    val produtoPreco: Double = 0.0,
    val dataCompra: Date = Date()
)