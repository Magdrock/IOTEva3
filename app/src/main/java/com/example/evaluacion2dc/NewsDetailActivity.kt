package com.example.evaluacion2dc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class NewsDetailActivity : AppCompatActivity() {

    private lateinit var tvTitle: TextView
    private lateinit var tvContent: TextView
    private lateinit var tvAuthor: TextView
    private lateinit var tvDate: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_news_detail)

        tvTitle = findViewById(R.id.tvDetailTitle)
        tvContent = findViewById(R.id.tvDetailContent)
        tvAuthor = findViewById(R.id.tvDetailAuthor)
        tvDate = findViewById(R.id.tvDetailDate)
        btnBack = findViewById(R.id.btnBack)

        val title = intent.getStringExtra("NEWS_TITLE") ?: ""
        val content = intent.getStringExtra("NEWS_CONTENT") ?: ""
        val author = intent.getStringExtra("NEWS_AUTHOR") ?: ""
        val date = intent.getStringExtra("NEWS_DATE") ?: ""

        tvTitle.text = title
        tvContent.text = content
        tvAuthor.text = "Autor: $author"
        tvDate.text = "Fecha: $date"

        btnBack.setOnClickListener {
            finish()
        }
    }
}