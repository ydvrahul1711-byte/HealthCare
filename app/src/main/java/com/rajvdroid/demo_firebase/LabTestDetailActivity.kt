package com.rajvdroid.demo_firebase



import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LabTestDetailActivity : AppCompatActivity() {

    private lateinit var tvPackageName: TextView
    private lateinit var tvTotalCost: TextView
    private lateinit var edDetails: EditText
    private lateinit var btnAddToCart: Button
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lab_test_detail)

        tvPackageName = findViewById(R.id.textViewHATitle)
        tvTotalCost = findViewById(R.id.textViewBMDTotalCost)
        edDetails = findViewById(R.id.editTextBMDMultiline)
        btnAddToCart = findViewById(R.id.buttonBMDAddToCart)
        btnBack = findViewById(R.id.buttonBMDBack)

        edDetails.keyListener = null  // make EditText non-editable

        val intent = intent
        val packageName = intent.getStringExtra("text1").orEmpty()
        val details = intent.getStringExtra("text2").orEmpty()
        val price = intent.getStringExtra("text3")?.toFloatOrNull() ?: 0f

        tvPackageName.text = packageName
        edDetails.setText(details)
        tvTotalCost.text = "Total Fees: $price/-"

        btnBack.setOnClickListener {
            startActivity(Intent(this, LabTestActivity::class.java))
        }

        btnAddToCart.setOnClickListener {
            val sharedPreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE)
            val username = sharedPreferences.getString("username", "").orEmpty()

            val db = Database(applicationContext, "healthcare", null, 1)

            if (db.checkCart(username, packageName) == 1) {
                Toast.makeText(applicationContext, "Product Already Added", Toast.LENGTH_SHORT).show()
            } else {
                db.addCart(username, packageName, price, "lab")
                Toast.makeText(applicationContext, "Record Inserted to Cart", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, LabTestActivity::class.java))
            }
        }
    }
}