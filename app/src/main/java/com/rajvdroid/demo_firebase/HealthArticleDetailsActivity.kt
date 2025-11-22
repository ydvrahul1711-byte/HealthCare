package com.rajvdroid.demo_firebase

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HealthArticleDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_health_article_details)

        // UI elements
        val titleView: TextView = findViewById(R.id.textViewHADTtitle)
        val imageView: ImageView = findViewById(R.id.imageViewHAD)
        val btnBack: Button = findViewById(R.id.buttonHADBack)

        // Get data from Intent
        val title = intent.getStringExtra("text1")   // Title text
        val imageResId = intent.getIntExtra("text2", R.drawable.health1) // Image resource

        // Set values
        titleView.text = title
        imageView.setImageResource(imageResId)

        // Back button
        btnBack.setOnClickListener {
            startActivity(Intent(this, HealthArticleActivity::class.java))
            finish()
        }
    }
}
