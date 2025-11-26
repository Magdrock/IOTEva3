package com.example.evaluacion2dc

import com.example.evaluacion2dc.R
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Esperar 3 segundos en el splash
        Handler(Looper.getMainLooper()).postDelayed({
            checkAuthAndRedirect()
        }, 3000) // 3 segundos para apreciar el diseño
    }

    private fun checkAuthAndRedirect() {
        val auth = Firebase.auth
        val currentUser = auth.currentUser

        val intent = if (currentUser != null) {
            Intent(this, HomeActivity::class.java)
        } else {
            Intent(this, LoginActivity::class.java)
        }

        startActivity(intent)
        finish()
    }
}