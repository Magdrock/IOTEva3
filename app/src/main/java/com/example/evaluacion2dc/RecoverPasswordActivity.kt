package com.example.evaluacion2dc

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.example.evaluacion2dc.R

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

        AlertDialog.Builder(this)
            .setTitle("📧 Correo Enviado")
            .setMessage("Se han enviado instrucciones de recuperación a:\n$email")
            .setPositiveButton("Aceptar") { dialog, which ->
                finish()
            }
            .show()
    }
}