package com.rajvdroid.demo_firebase


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.SimpleAdapter
import androidx.appcompat.app.AppCompatActivity

class LabTestActivity : AppCompatActivity() {

    private val packages = arrayOf(
        arrayOf("Package 1: Full Body Checkup", "", "", "", "999"),
        arrayOf("Package 2: Blood Glucose Fasting", "", "", "", "299"),
        arrayOf("Package 3: COVID-19 Antibody", "", "", "", "899"),
        arrayOf("Package 4: Thread Check", "", "", "", "499"),
        arrayOf("Package 5: Immunity Check", "", "", "", "699")
    )

    private val packageDetails = arrayOf(
        "Blood Glucose Fasting\n" +
                "Complete Hemogram\n" +
                "HVAIC\n" +
                "Iron Studies\n" +
                "Kidney Function Test\n" +
                "LDM Loctate Dehydrogreon, Serum\n" +
                "Lipis Profile\n" +
                "Liver Function Test",
        "Blood Glucose Fasting",
        "COVID-19 Antibody- 1pG",
        "Thyroid Profile-Total (T3,T4 & TSH Ultra Sensitive)",
        "Complete Hemogram\n" +
                "CRP (C Reactive Protein) Quantitative, Serum\n" +
                "Iron Studies\n" +
                "Kidney Function\n" +
                "Vitamin $ Total-25 Hygeon\n" +
                "Liver Function Test\n" +
                "Lipid Profile"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lab_test)

        val btnGoToCart: Button = findViewById(R.id.buttonBMGoToCart)
        val btnBack: Button = findViewById(R.id.buttonBMBack)
        val listView: ListView = findViewById(R.id.listViewBM)

        // Back button
        btnBack.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        // Build list for adapter
        val list = ArrayList<HashMap<String, String>>().apply {
            packages.forEach { pkg ->
                add(
                    hashMapOf(
                        "line1" to pkg[0],
                        "line2" to pkg[1],
                        "line3" to pkg[2],
                        "line4" to pkg[3],
                        "line5" to "Total Fees: ${pkg[4]}/-"
                    )
                )
            }
        }

        // Adapter setup
        val sa = SimpleAdapter(
            this,
            list,
            R.layout.multi_lines,
            arrayOf("line1", "line2", "line3", "line4", "line5"),
            intArrayOf(R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e)
        )
        listView.adapter = sa

        // List item click
        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, LabTestDetailActivity::class.java).apply {
                putExtra("text1", packages[position][0])
                putExtra("text2", packageDetails[position])
                putExtra("text3", packages[position][4])
            }
            startActivity(intent)
        }

        // Go to cart
        btnGoToCart.setOnClickListener {
            startActivity(Intent(this, CartLabActivity::class.java))
        }
    }
}