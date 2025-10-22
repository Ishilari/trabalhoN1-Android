package com.example.lojadedoces.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.lojadedoces.R
import com.example.lojadedoces.data.Produto
import java.text.NumberFormat
import java.util.Locale

class ProdutoAdapter(
    private val produtos: List<Produto>,
    private val onItemClick: (Produto) -> Unit
) : RecyclerView.Adapter<ProdutoAdapter.ProdutoViewHolder>() {

    class ProdutoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imagem: ImageView = itemView.findViewById(R.id.iv_produto_imagem)
        val nome: TextView = itemView.findViewById(R.id.tv_produto_nome)
        val preco: TextView = itemView.findViewById(R.id.tv_produto_preco)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProdutoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produto, parent, false)
        return ProdutoViewHolder(view)
    }

    override fun getItemCount(): Int = produtos.size

    override fun onBindViewHolder(holder: ProdutoViewHolder, position: Int) {
        val produto = produtos[position]
        holder.nome.text = produto.nome

        val formatador = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
        holder.preco.text = formatador.format(produto.preco)

        Glide.with(holder.itemView.context)
            .load(produto.urlImagem)
            .placeholder(R.drawable.ic_launcher_background)
            .into(holder.imagem)

        holder.itemView.setOnClickListener {
            onItemClick(produto)
        }
    }
}