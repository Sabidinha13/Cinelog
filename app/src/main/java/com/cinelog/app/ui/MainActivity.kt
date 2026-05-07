package com.cinelog.app.ui

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.cinelog.app.R
import com.cinelog.app.databinding.ActivityMainBinding

/**
 * MainActivity - Activity principal que hospeda o Bottom Navigation e os Fragments.
 *
 * CICLO DE VIDA DA ACTIVITY:
 * onCreate  → Activity sendo criada (configurar UI, binding, navegação)
 * onStart   → Activity ficando visível
 * onResume  → Activity em primeiro plano, interagindo com usuário
 * onPause   → Activity perdendo foco (outra app vem à frente)
 * onStop    → Activity não visível
 * onDestroy → Activity sendo destruída definitivamente
 */
class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivity_Lifecycle"
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - Activity criada, configurando UI")

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNavigation()
    }

    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        // Bottom Navigation conectado ao NavController
        binding.bottomNavigation.setupWithNavController(navController)
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() - Activity ficando visível")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() - Activity em primeiro plano, usuário pode interagir")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause() - Activity perdendo foco (outra app/dialog à frente)")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop() - Activity não está mais visível")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart() - Activity voltando de onStop()")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy() - Activity sendo destruída")
    }
}
