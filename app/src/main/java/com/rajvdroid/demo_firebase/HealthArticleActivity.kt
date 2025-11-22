package com.rajvdroid.demo_firebase

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.SimpleAdapter
import androidx.appcompat.app.AppCompatActivity

class HealthArticleActivity : AppCompatActivity() {

    // Article data
    private val healthDetails = arrayOf(
        arrayOf("Walking Daily", "", "", "", "Click More Details"),
        arrayOf("Home care of COVID-19", "", "", "", "Click More Details"),
        arrayOf("Stop Smoking", "", "", "", "Click More Details"),
        arrayOf("Menstrual Cramps", "", "", "", "Click More Details"),
        arrayOf("Healthy Gut", "", "", "", "Click More Details")
    )

    // Images for each article
    private val images = intArrayOf(
        R.drawable.health1,
        R.drawable.health2,
        R.drawable.health3,
        R.drawable.health4,
        R.drawable.health5
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_health_article)

        val lst: ListView = findViewById(R.id.listViewHA)
        val btnBack: Button = findViewById(R.id.buttonHABack)

        // Back button → HomeActivity
        btnBack.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        // Build list for SimpleAdapter
        val list = ArrayList<HashMap<String, String>>()
        for (i in healthDetails.indices) {
            val item = HashMap<String, String>()
            item["line1"] = healthDetails[i][0]
            item["line2"] = healthDetails[i][1]
            item["line3"] = healthDetails[i][2]
            item["line4"] = healthDetails[i][3]
            item["line5"] = healthDetails[i][4]
            list.add(item)
        }

        // Adapter setup
        val sa = SimpleAdapter(
            this,
            list,
            R.layout.multi_lines,
            arrayOf("line1", "line2", "line3", "line4", "line5"),
            intArrayOf(R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e)
        )
        lst.adapter = sa

        // On item click → open details page
        lst.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, HealthArticleDetailsActivity::class.java)
            intent.putExtra("text1", healthDetails[position][0]) // Title
            intent.putExtra("text2", images[position])           // Image resource ID
            startActivity(intent)
        }
    }
}
