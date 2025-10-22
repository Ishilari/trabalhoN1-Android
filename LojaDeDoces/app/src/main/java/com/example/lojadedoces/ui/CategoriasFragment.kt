package com.example.lojadedoces.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lojadedoces.R
import com.example.lojadedoces.network.RetrofitClient
import com.example.lojadedoces.ui.adapter.CategoriaAdapter
import kotlinx.coroutines.launch

class CategoriasFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_categorias, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.rv_categorias)
        progressBar = view.findViewById(R.id.progress_bar_categorias)

        recyclerView.layoutManager = GridLayoutManager(context, 2)

        fetchCategorias()
    }

    private fun fetchCategorias() {
        progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.getDados()

                progressBar.visibility = View.GONE

                val adapter = CategoriaAdapter(response.categorias)

                recyclerView.adapter = adapter

            } catch (e: Exception) {
                progressBar.visibility = View.GONE
                Log.e("CategoriasFragment", "Erro ao buscar categorias", e)
                Toast.makeText(context, "Falha ao carregar categorias.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}