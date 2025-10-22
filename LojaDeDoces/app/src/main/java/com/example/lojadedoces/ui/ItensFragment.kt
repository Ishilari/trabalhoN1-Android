package com.example.lojadedoces.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lojadedoces.R
import com.example.lojadedoces.data.Produto
import com.example.lojadedoces.network.RetrofitClient
import com.example.lojadedoces.ui.adapter.ProdutoAdapter
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.launch
import java.util.Date

class ItensFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar

    private val auth by lazy { FirebaseAuth.getInstance() }
    private val db by lazy { Firebase.firestore }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_itens, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        recyclerView = view.findViewById(R.id.rv_produtos)
        progressBar = view.findViewById(R.id.progress_bar)
        recyclerView.layoutManager = GridLayoutManager(context, 2)
        fetchProdutos()
    }

    private fun fetchProdutos() {
        progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.getDados()
                progressBar.visibility = View.GONE

                val adapter = ProdutoAdapter(response.produtos) { produtoClicado ->
                    handleProdutoClick(produtoClicado)
                }
                recyclerView.adapter = adapter

            } catch (e: Exception) {
                progressBar.visibility = View.GONE
                Log.e("ItensFragment", "Erro ao buscar produtos", e)
                Toast.makeText(context, "Falha ao carregar itens.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun handleProdutoClick(produto: Produto) {
        val currentUser = auth.currentUser
        if (currentUser == null) {
            Toast.makeText(context, "Você precisa fazer login para comprar.", Toast.LENGTH_LONG).show()
            findNavController().navigate(R.id.loginFragment)
        } else {
            showConfirmationDialog(produto, currentUser.uid)
        }
    }

    private fun showConfirmationDialog(produto: Produto, userId: String) {
        AlertDialog.Builder(requireContext())
            .setTitle("Confirmar Compra")
            .setMessage("Deseja comprar o item '${produto.nome}' por R$${produto.preco}?")
            .setPositiveButton("Confirmar") { dialog, _ ->
                salvarCompraNoFirestore(produto, userId)
                dialog.dismiss()
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog.dismiss()
            }
            .create()
            .show()
    }

    private fun salvarCompraNoFirestore(produto: Produto, userId: String) {
        val compra = hashMapOf(
            "produtoNome" to produto.nome,
            "produtoPreco" to produto.preco,
            "dataCompra" to Date()
        )

        db.collection("usuarios").document(userId).collection("compras")
            .add(compra)
            .addOnSuccessListener { documentReference ->
                Log.d("ItensFragment", "Documento salvo com ID: ${documentReference.id}")
                Toast.makeText(context, "${produto.nome} comprado com sucesso!", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Log.w("ItensFragment", "Erro ao salvar documento", e)
                Toast.makeText(context, "Falha ao registrar a compra.", Toast.LENGTH_SHORT).show()
            }
    }
}