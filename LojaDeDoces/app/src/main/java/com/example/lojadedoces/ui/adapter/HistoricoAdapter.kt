package com.example.lojadedoces.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.lojadedoces.R
import com.example.lojadedoces.data.Compra
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Locale

class HistoricoAdapter(private val compras: List<Compra>) :
    RecyclerView.Adapter<HistoricoAdapter.HistoricoViewHolder>() {

    class HistoricoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nome: TextView = itemView.findViewById(R.id.tv_compra_nome)
        val preco: TextView = itemView.findViewById(R.id.tv_compra_preco)
        val data: TextView = itemView.findViewById(R.id.tv_compra_data)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoricoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_compra, parent, false)
        return HistoricoViewHolder(view)
    }

    override fun getItemCount(): Int = compras.size

    override fun onBindViewHolder(holder: HistoricoViewHolder, position: Int) {
        val compra = compras[position]

        holder.nome.text = compra.produtoNome

        val formatadorMoeda = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
        holder.preco.text = formatadorMoeda.format(compra.produtoPreco)

        val formatadorData = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale("pt", "BR"))
        holder.data.text = formatadorData.format(compra.dataCompra)
    }
}