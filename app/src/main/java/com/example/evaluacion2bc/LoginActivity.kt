package com.example.evaluacion2bc

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AlertDialog

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var btnRecover: Button
    private lateinit var btnRegister: Button
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Vincular vistas
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnRecover = findViewById(R.id.btnRecover)
        btnRegister = findViewById(R.id.btnRegister)
        progressBar = findViewById(R.id.progressBar)

        // Botón Login - Simulado por ahora
        btnLogin.setOnClickListener {
            loginUser()
        }

        // Botón Recuperar Contraseña
        btnRecover.setOnClickListener {
            val intent = Intent(this, RecoverPasswordActivity::class.java)
            startActivity(intent)
        }

        // Botón Registrar Cuenta
        btnRegister.setOnClickListener {
            val intent = Intent(this, RegisterAccountActivity::class.java)
            startActivity(intent)
        }
    }

    private fun loginUser() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.length < 6) {
            Toast.makeText(this, "La contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show()
            return
        }

        showLoading(true)

        // Simular proceso de login (2 segundos) - CORREGIDO
        Handler(Looper.getMainLooper()).postDelayed({
            showLoading(false)

            // Login exitoso - mostrar mensaje IoT
            AlertDialog.Builder(this)
                .setTitle("✅ Conexión IoT Establecida")
                .setMessage("Inicio de sesión exitoso\nUsuario: $email\nDispositivos conectados: 3\nRed: SmartHome_WiFi")
                .setPositiveButton("Continuar al Dashboard") { dialog, which ->
                    val intent = Intent(this, DashboardActivity::class.java)
                    startActivity(intent)
                    finish()
                }
                .show()
        }, 2000)
    }

    private fun showLoading(show: Boolean) {
        progressBar.visibility = if (show) android.view.View.VISIBLE else android.view.View.GONE
        btnLogin.isEnabled = !show
        btnRecover.isEnabled = !show
        btnRegister.isEnabled = !show
    }
}