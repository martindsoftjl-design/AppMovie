package com.cibertec.movieapp

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.cibertec.movieapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //  Obtener NavController
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        //  Conectar BottomNavigationView con NavController
        binding.bottomNav.setupWithNavController(navController)

        //  Mostrar/ocultar barra según el fragmento
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
               // R.id.detailFragment -> binding.bottomNav.visibility = View.GONE
                R.id.loginFragment -> binding.bottomNav.visibility = View.GONE
                R.id.registerFragment -> binding.bottomNav.visibility = View.GONE
                else -> binding.bottomNav.visibility = View.VISIBLE
            }
        }
    }
}