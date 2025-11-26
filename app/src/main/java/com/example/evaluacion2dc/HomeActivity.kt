package com.example.evaluacion2dc

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class HomeActivity : AppCompatActivity() {

    private lateinit var btnLogout: Button
    private lateinit var btnAddNews: Button
    private lateinit var tvWelcome: TextView
    private lateinit var recyclerView: RecyclerView

    private val db = Firebase.firestore
    private val newsList = mutableListOf<News>()
    private lateinit var adapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        initViews()
        setupRecyclerView()
        loadNews()

        btnLogout.setOnClickListener {
            Firebase.auth.signOut()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnAddNews.setOnClickListener {
            val intent = Intent(this, AddNewsActivity::class.java)
            startActivityForResult(intent, 100) // Cambiado a startActivityForResult
        }
    }

    // NUEVO MÉTODO: Se ejecuta cuando volvemos de AddNewsActivity
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100) {
            // Recargar las noticias cuando volvemos de agregar una nueva
            loadNews()
        }
    }

    // NUEVO MÉTODO: También recargar cuando la app vuelve a primer plano
    override fun onResume() {
        super.onResume()
        loadNews()
    }

    private fun initViews() {
        btnLogout = findViewById(R.id.btnLogout)
        btnAddNews = findViewById(R.id.btnAddNews)
        tvWelcome = findViewById(R.id.tvWelcome)
        recyclerView = findViewById(R.id.recyclerViewNews)

        val user = Firebase.auth.currentUser
        tvWelcome.text = "Bienvenido: ${user?.email ?: "Usuario"}"
    }

    private fun setupRecyclerView() {
        adapter = NewsAdapter(newsList) { news ->
            val intent = Intent(this, NewsDetailActivity::class.java)
            intent.putExtra("NEWS_ID", news.id)
            intent.putExtra("NEWS_TITLE", news.title)
            intent.putExtra("NEWS_CONTENT", news.content)
            intent.putExtra("NEWS_AUTHOR", news.author)
            intent.putExtra("NEWS_DATE", news.date)
            startActivity(intent)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun loadNews() {
        db.collection("news")
            .get()
            .addOnSuccessListener { result ->
                newsList.clear()
                for (document in result) {
                    val news = document.toObject(News::class.java).copy(id = document.id)
                    newsList.add(news)
                }
                // Ordenar por fecha (más recientes primero)
                newsList.sortByDescending { it.date }
                adapter.notifyDataSetChanged()
            }
            .addOnFailureListener { exception ->
                // Manejar error
            }
    }
}