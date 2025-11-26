package com.example.evaluacion2dc

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class RecoverPasswordActivity : AppCompatActivity() {

    private lateinit var etEmailRecover: EditText
    private lateinit var btnRecoverPassword: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recover_password)

        etEmailRecover = findViewById(R.id.etEmailRecover)
        btnRecoverPassword = findViewById(R.id.btnRecoverPassword)

        btnRecoverPassword.setOnClickListener {
            recoverPassword()
        }
    }

    private fun recoverPassword() {
        val email = etEmailRecover.text.toString().trim()

        if (email.isEmpty()) {
            Toast.makeText(this, "Ingresa tu correo electrónico", Toast.LENGTH_SHORT).show()
            return
        }

        // Verificar si el usuario existe en Firebase
        Firebase.auth.fetchSignInMethodsForEmail(email)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val signInMethods = task.result?.signInMethods
                    if (signInMethods.isNullOrEmpty()) {
                        // El usuario NO existe
                        AlertDialog.Builder(this)
                            .setTitle("❌ Correo No Registrado")
                            .setMessage("El correo $email no está registrado en el sistema.")
                            .setPositiveButton("Aceptar", null)
                            .show()
                    } else {
                        // El usuario EXISTE, enviar correo de recuperación
                        sendPasswordResetEmail(email)
                    }
                } else {
                    AlertDialog.Builder(this)
                        .setTitle("❌ Error")
                        .setMessage("Error al verificar el correo: ${task.exception?.message}")
                        .setPositiveButton("Aceptar", null)
                        .show()
                }
            }
    }

    private fun sendPasswordResetEmail(email: String) {
        Firebase.auth.sendPasswordResetEmail(email)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    AlertDialog.Builder(this)
                        .setTitle("✅ Correo Enviado")
                        .setMessage("Se han enviado instrucciones de recuperación a:\n$email\n\nRevisa tu bandeja de entrada y sigue las instrucciones para restablecer tu contraseña.")
                        .setPositiveButton("Aceptar") { dialog, which ->
                            finish()
                        }
                        .show()
                } else {
                    AlertDialog.Builder(this)
                        .setTitle("❌ Error")
                        .setMessage("No se pudo enviar el correo: ${task.exception?.message}")
                        .setPositiveButton("Aceptar", null)
                        .show()
                }
            }
    }
}