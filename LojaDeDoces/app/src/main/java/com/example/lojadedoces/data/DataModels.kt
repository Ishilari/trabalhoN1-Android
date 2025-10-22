package com.example.lojadedoces.data

import com.google.gson.annotations.SerializedName

// objet do json p/contém lista de categorias e lista produtos.
data class ApiResponse(
    val categorias: List<Categoria>,
    val produtos: List<Produto>
)

//  "molde" p cada categoria.
data class Categoria(
    val nome: String,
    @SerializedName("foto_url")
    val fotoUrl: String
)

//"molde" p produto (doce).
data class Produto(
    val id: Int,
    val nome: String,
    val descricao: String,
    val preco: Double,
    val categoria: String,
    @SerializedName("url_imagem")
    val urlImagem: String
)