package com.example.lojadedoces.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lojadedoces.R
import com.example.lojadedoces.data.Compra
import com.example.lojadedoces.ui.adapter.HistoricoAdapter
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class HistoryFragment : Fragment() {

    private val auth by lazy { Firebase.auth }
    private val db by lazy { Firebase.firestore }

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var textoVazio: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_history, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        recyclerView = view.findViewById(R.id.rv_historico)
        progressBar = view.findViewById(R.id.progress_bar_historico)
        textoVazio = view.findViewById(R.id.tv_historico_vazio)

        recyclerView.layoutManager = LinearLayoutManager(context)

        fetchHistoricoCompras()
    }

    private fun fetchHistoricoCompras() {
        progressBar.visibility = View.VISIBLE
        val user = auth.currentUser

        if (user != null) {
            db.collection("usuarios").document(user.uid).collection("compras")
                .orderBy("dataCompra", Query.Direction.DESCENDING)
                .get()
                .addOnSuccessListener { result ->
                    progressBar.visibility = View.GONE
                    val listaCompras = result.toObjects(Compra::class.java)

                    if (listaCompras.isEmpty()) {
                        textoVazio.visibility = View.VISIBLE
                        recyclerView.visibility = View.GONE
                    } else {
                        textoVazio.visibility = View.GONE
                        recyclerView.visibility = View.VISIBLE
                        recyclerView.adapter = HistoricoAdapter(listaCompras)
                    }
                }
                .addOnFailureListener { exception ->
                    progressBar.visibility = View.GONE
                    Log.w("HistoryFragment", "Erro ao buscar documentos.", exception)
                }
        } else {
            progressBar.visibility = View.GONE
            textoVazio.text = "Faça login para ver seu histórico."
            textoVazio.visibility = View.VISIBLE
        }
    }
}