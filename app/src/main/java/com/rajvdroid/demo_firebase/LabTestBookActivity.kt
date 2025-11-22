package com.rajvdroid.demo_firebase

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LabTestBookActivity : AppCompatActivity() {

    private lateinit var edName: EditText
    private lateinit var edAddress: EditText
    private lateinit var edPincode: EditText
    private lateinit var edContact: EditText
    private lateinit var btnBooking: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lab_test_book)

        edName = findViewById(R.id.editTextBMBFullName)
        edAddress = findViewById(R.id.editTextBMBAddress)
        edPincode = findViewById(R.id.editTextBMBPinCode)
        edContact = findViewById(R.id.editTextBMBContact)
        btnBooking = findViewById(R.id.buttonBMBBooking)

        val intent = intent
        val price = intent.getStringExtra("price")?.split(":") ?: listOf("","0")
        val date = intent.getStringExtra("date") ?: ""
        val time = intent.getStringExtra("time") ?: ""

        btnBooking.setOnClickListener {
            val sharedPreferences: SharedPreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE)
            val username = sharedPreferences.getString("username", "").orEmpty()

            val db = Database(applicationContext, "healthcare", null, 1)
            db.addOrder(
                username,
                edName.text.toString(),
                edAddress.text.toString(),
                edContact.text.toString(),
                edPincode.text.toString().toIntOrNull() ?: 0,
                date,
                time,
                price.getOrNull(1)?.toFloatOrNull() ?: 0f,
                "lab"
            )
            db.removeCart(username, "lab")

            Toast.makeText(applicationContext, "Your Booking is done successfully", Toast.LENGTH_LONG).show()
            startActivity(Intent(this, HomeActivity::class.java))
        }
    }
}