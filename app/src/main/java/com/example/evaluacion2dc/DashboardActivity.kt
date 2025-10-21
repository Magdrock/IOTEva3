package com.example.evaluacion2dc

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat

class DashboardActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var btnLogout: Button
    private lateinit var btnControlLuz: Button
    private lateinit var btnControlTemperatura: Button
    private lateinit var tvEstadoLuz: TextView
    private lateinit var tvTemperatura: TextView

    private var luzEncendida = false
    private var temperatura = 22

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Vincular vistas
        tvWelcome = findViewById(R.id.tvWelcome)
        btnLogout = findViewById(R.id.btnLogout)
        btnControlLuz = findViewById(R.id.btnControlLuz)
        btnControlTemperatura = findViewById(R.id.btnControlTemperatura)
        tvEstadoLuz = findViewById(R.id.tvEstadoLuz)
        tvTemperatura = findViewById(R.id.tvTemperatura)

        // Usar string resource en lugar de hardcoded
        tvWelcome.text = "Bienvenido: usuario@iot.com"
        actualizarInterfazDispositivos()

        btnControlLuz.setOnClickListener { toggleLuz() }
        btnControlTemperatura.setOnClickListener { ajustarTemperatura() }

        btnLogout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("🔒 Cerrar Sesión")
                .setMessage("¿Estás seguro de que quieres salir?")
                .setPositiveButton("Sí") { dialog, which ->
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                    finish()
                    Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }

    private fun toggleLuz() {
        luzEncendida = !luzEncendida
        Toast.makeText(this,
            if (luzEncendida) "💡 Luz ENCENDIDA"
            else "🌙 Luz APAGADA",
            Toast.LENGTH_SHORT).show()
        actualizarInterfazDispositivos()
    }

    private fun ajustarTemperatura() {
        AlertDialog.Builder(this)
            .setTitle("🌡️ Control de Temperatura")
            .setMessage("Temperatura actual: ${temperatura}°C")
            .setPositiveButton("➕ Aumentar") { dialog, which ->
                temperatura++
                Toast.makeText(this, "Temperatura: ${temperatura}°C", Toast.LENGTH_SHORT).show()
                actualizarInterfazDispositivos()
            }
            .setNegativeButton("➖ Disminuir") { dialog, which ->
                temperatura--
                Toast.makeText(this, "Temperatura: ${temperatura}°C", Toast.LENGTH_SHORT).show()
                actualizarInterfazDispositivos()
            }
            .setNeutralButton("Cancelar", null)
            .show()
    }

    private fun actualizarInterfazDispositivos() {
        if (luzEncendida) {
            tvEstadoLuz.text = "🔴 Estado: ENCENDIDA"
            btnControlLuz.text = "APAGAR LUZ"
            btnControlLuz.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
        } else {
            tvEstadoLuz.text = "🟢 Estado: APAGADA"
            btnControlLuz.text = "ENCENDER LUZ"
            btnControlLuz.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_green_light))
        }
        tvTemperatura.text = "🌡️ Temperatura: ${temperatura}°C"
    }
}