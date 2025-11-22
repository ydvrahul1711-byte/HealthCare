package com.rajvdroid.demo_firebase



import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val sharedPreferences: SharedPreferences =
            getSharedPreferences("shared_prefs", Context.MODE_PRIVATE)
        val username = sharedPreferences.getString("username", "") ?: ""

        Toast.makeText(applicationContext, "Welcome $username", Toast.LENGTH_SHORT).show()

        val exit: CardView = findViewById(R.id.cardExit)
        exit.setOnClickListener {
            val editor = sharedPreferences.edit()
            editor.clear()
            editor.apply()
            startActivity(Intent(this@HomeActivity, LoginActivity::class.java))
        }

        val findDoctor: CardView = findViewById(R.id.cardFindDoctor)
        findDoctor.setOnClickListener {
            startActivity(Intent(this@HomeActivity, FindDoctorActivity::class.java))
        }

        val cardLabTest: CardView = findViewById(R.id.cardLabTest)
        cardLabTest.setOnClickListener {
            startActivity(Intent(this@HomeActivity, LabTestActivity::class.java))
        }

        val orderDetails: CardView = findViewById(R.id.cardOrderDetails)
        orderDetails.setOnClickListener {
            startActivity(Intent(this@HomeActivity, OrderDetailsActivity::class.java))
        }

        val buyMedicine: CardView = findViewById(R.id.cardBuyMedicine)
        buyMedicine.setOnClickListener {
            startActivity(Intent(this@HomeActivity, BuyMedicineActivity::class.java))
        }

        val health: CardView = findViewById(R.id.cardHealthDoctor)
        health.setOnClickListener {
            startActivity(Intent(this@HomeActivity, HealthArticleActivity::class.java))
        }
    }
}