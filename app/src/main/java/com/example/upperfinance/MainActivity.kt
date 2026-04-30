package com.example.upperfinance

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d("CicloDeVida", "MainActivity: onCreate - Iniciando a Activity")

        val navView: BottomNavigationView = findViewById(R.id.bottom_navigation)

        // Ao abrir o app, carrega a tela Home automaticamente
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, Home()) // Agora chama a nossa classe Home
                .commit()
        }

        navView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.container, Home())
                        .commit()
                    true
                }
                R.id.nav_extrato -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.container, Extrato()) // Vai direto pro extrato pela BottomNav
                        .commit()
                    true
                }
                else -> false
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("CicloDeVida", "MainActivity: onStart - A tela está visível")
    }
}