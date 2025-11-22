package com.rajvdroid.demo_firebase


import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BuyMedicineDetailsActivity : AppCompatActivity() {

    private lateinit var tvPackages: TextView
    private lateinit var tvTotalCost: TextView
    private lateinit var edDetails: EditText
    private lateinit var btnBack: Button
    private lateinit var btnAddToCart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_buy_medicine_details)

        tvPackages = findViewById(R.id.textViewHATitle)
        edDetails = findViewById(R.id.editTextBMDMultiline)
        tvTotalCost = findViewById(R.id.textViewBMDTotalCost)
        btnAddToCart = findViewById(R.id.buttonBMDAddToCart)
        btnBack = findViewById(R.id.buttonBMDBack)

        // Make EditText read-only
        edDetails.keyListener = null

        val intent = intent
        val title = intent.getStringExtra("text1") ?: ""
        val details = intent.getStringExtra("text2") ?: ""
        val cost = intent.getStringExtra("text3") ?: "0"

        tvPackages.text = title
        edDetails.setText(details)
        tvTotalCost.text = "Total Cost:$cost/-"

        btnBack.setOnClickListener {
            startActivity(Intent(this@BuyMedicineDetailsActivity, BuyMedicineActivity::class.java))
        }

        btnAddToCart.setOnClickListener {
            val sharedPreferences: SharedPreferences =
                getSharedPreferences("shared_prefs", Context.MODE_PRIVATE)
            val username = sharedPreferences.getString("username", "") ?: ""
            val product = tvPackages.text.toString()
            val price = cost.toFloatOrNull() ?: 0f

            val db = Database(applicationContext, "healthcare", null, 1)
            if (db.checkCart(username, product) == 1) {
                Toast.makeText(applicationContext, "Product Already Added", Toast.LENGTH_SHORT).show()
            } else {
                db.addCart(username, product, price, "medicine")
                Toast.makeText(applicationContext, "Record Inserted to Cart", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@BuyMedicineDetailsActivity, BuyMedicineActivity::class.java))
            }
        }
    }
}