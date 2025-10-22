package com.example.lojadedoces

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var authStateListener: FirebaseAuth.AuthStateListener
    private lateinit var navController: NavController
    private lateinit var bottomNavView: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        auth = FirebaseAuth.getInstance()
        bottomNavView = findViewById(R.id.bottom_nav_view)
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        setupManualNavigation()

        createAuthStateListener()
    }

    private fun setupManualNavigation() {
        bottomNavView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.itensFragment -> {
                    navController.navigate(R.id.itensFragment)
                    true
                }
                R.id.categoriasFragment -> {
                    navController.navigate(R.id.categoriasFragment)
                    true
                }
                R.id.historyFragment -> {
                    navController.navigate(R.id.historyFragment)
                    true
                }
                R.id.authentication_item -> {
                    if (auth.currentUser != null) {
                        navController.navigate(R.id.profileFragment)
                    } else {
                        navController.navigate(R.id.loginFragment)
                    }
                    true
                }
                else -> false
            }
        }
    }

    //ação de troca (o authsatetelisterner é um alarme)
    private fun createAuthStateListener() {
        authStateListener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            val user = firebaseAuth.currentUser //verifica usuario atual
            val menu = bottomNavView.menu

            val authMenuItem = menu.findItem(R.id.authentication_item)
            val historyMenuItem = menu.findItem(R.id.historyFragment)

            //se esta login
            if (user != null) {
                authMenuItem.title = "Perfil"
                authMenuItem.icon = ContextCompat.getDrawable(this, R.drawable.ic_person)

                historyMenuItem.isVisible = true
            }
            else {// do contrario
                authMenuItem.title = "Login"
                authMenuItem.icon = ContextCompat.getDrawable(this, R.drawable.ic_login)

                historyMenuItem.isVisible = false

                val currentDestinationId = navController.currentDestination?.id
                if (currentDestinationId == R.id.profileFragment || currentDestinationId == R.id.historyFragment) {
                    navController.navigate(R.id.itensFragment)
                }
            }
        }
    }


    override fun onResume() {
        super.onResume()
        auth.addAuthStateListener(authStateListener)
    }

    override fun onPause() {
        super.onPause()
        auth.removeAuthStateListener(authStateListener)
    }
}