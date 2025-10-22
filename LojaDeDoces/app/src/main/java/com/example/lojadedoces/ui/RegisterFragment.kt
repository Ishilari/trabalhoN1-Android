package com.example.lojadedoces.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.lojadedoces.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import android.widget.TextView

class RegisterFragment : Fragment() {

    private lateinit var auth: FirebaseAuth

    private lateinit var emailEditText: EditText
    private lateinit var senhaEditText: EditText
    private lateinit var criarContaButton: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var loginLink: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = Firebase.auth

        emailEditText = view.findViewById(R.id.et_email_register)
        senhaEditText = view.findViewById(R.id.et_senha_register)
        criarContaButton = view.findViewById(R.id.btn_criar_conta)
        progressBar = view.findViewById(R.id.progress_bar_register)
        loginLink = view.findViewById(R.id.tv_link_login)

        criarContaButton.setOnClickListener {
            registrarUsuario()
        }
        loginLink.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun registrarUsuario() {
        val email = emailEditText.text.toString().trim()
        val senha = senhaEditText.text.toString().trim()

        if (email.isEmpty() || senha.isEmpty()) {
            Toast.makeText(context, "Por favor, preencha todos os campos.", Toast.LENGTH_SHORT).show()
            return
        }

        progressBar.visibility = View.VISIBLE

        auth.createUserWithEmailAndPassword(email, senha)
            .addOnCompleteListener(requireActivity()) { task ->
                progressBar.visibility = View.GONE
                if (task.isSuccessful) {
                    Log.d("RegisterFragment", "createUserWithEmail:success")
                    Toast.makeText(context, "Usuário registrado! Faça o login.", Toast.LENGTH_LONG).show()
                    findNavController().popBackStack()
                } else {
                    Log.w("RegisterFragment", "createUserWithEmail:failure", task.exception)
                    Toast.makeText(context, "Falha no registro: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }
}