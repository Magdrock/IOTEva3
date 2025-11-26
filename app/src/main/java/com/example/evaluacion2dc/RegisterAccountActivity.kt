package com.example.evaluacion2dc

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class RegisterAccountActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_account)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnRegister = findViewById(R.id.btnRegisterAccount)

        btnRegister.setOnClickListener {
            registerUser()
        }
    }

    private fun registerUser() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            showErrorDialog("Por favor completa todos los campos")
            return
        }

        if (password.length < 6) {
            showErrorDialog("La contraseña debe tener al menos 6 caracteres")
            return
        }

        // Crear usuario en Firebase Auth
        Firebase.auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    showSuccessDialog(email)
                } else {
                    showErrorDialog("Error al crear cuenta: ${task.exception?.message}")
                }
            }
    }

    private fun showSuccessDialog(email: String) {
        AlertDialog.Builder(this)
            .setTitle("✅ Cuenta IoT Creada")
            .setMessage("Registro exitoso\nUsuario: $email\nTu cuenta IoT ha sido creada en Firebase")
            .setPositiveButton("Continuar al Login") { dialog, which ->
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish()
            }
            .setCancelable(false)
            .show()
    }

    private fun showErrorDialog(message: String) {
        AlertDialog.Builder(this)
            .setTitle("❌ Error")
            .setMessage(message)
            .setPositiveButton("Aceptar", null)
            .show()
    }
}