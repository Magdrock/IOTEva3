package com.example.evaluacion2dc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class AddNewsActivity : AppCompatActivity() {

    private lateinit var etTitle: EditText
    private lateinit var etSummary: EditText
    private lateinit var etContent: EditText
    private lateinit var etAuthor: EditText
    private lateinit var btnSave: Button
    private lateinit var btnCancel: Button

    private val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_news)

        initViews()

        btnSave.setOnClickListener {
            saveNews()
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun initViews() {
        etTitle = findViewById(R.id.etTitle)
        etSummary = findViewById(R.id.etSummary)
        etContent = findViewById(R.id.etContent)
        etAuthor = findViewById(R.id.etAuthor)
        btnSave = findViewById(R.id.btnSave)
        btnCancel = findViewById(R.id.btnCancel)

        // Auto-completar autor con el email del usuario logueado
        val user = Firebase.auth.currentUser
        etAuthor.setText(user?.email ?: "")
    }

    private fun saveNews() {
        val title = etTitle.text.toString().trim()
        val summary = etSummary.text.toString().trim()
        val content = etContent.text.toString().trim()
        val author = etAuthor.text.toString().trim()

        if (title.isEmpty() || summary.isEmpty() || content.isEmpty() || author.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val news = News(
            title = title,
            summary = summary,
            content = content,
            author = author,
            date = News.getCurrentDate()
        )

        db.collection("news")
            .add(news)
            .addOnSuccessListener { documentReference ->
                Toast.makeText(this, "Noticia guardada exitosamente", Toast.LENGTH_SHORT).show()
                setResult(RESULT_OK) // ← LÍNEA NUEVA PARA AVISAR AL HOME
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al guardar: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}