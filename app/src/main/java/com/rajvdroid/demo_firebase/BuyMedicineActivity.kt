package com.rajvdroid.demo_firebase

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.Button
import android.widget.ListView
import android.widget.SimpleAdapter
import androidx.appcompat.app.AppCompatActivity

class BuyMedicineActivity : AppCompatActivity() {

    private val packages = arrayOf(
        arrayOf("Rise-0000[] Capsule", "", "", "", "50"),
        arrayOf("HealthVit Chronium Picolinate 208mcg Capsule", "", "", "", "305"),
        arrayOf("Vitamin B Complex Capsules", "", "", "", "448"),
        arrayOf("Inlife Vitamin E Wheat Germ Oil Capsule", "", "", "", "539"),
        arrayOf("Bolo 658 Tablet", "", "", "", "38"),
        arrayOf("Crotin 650 Tablet", "", "", "", "150"),
        arrayOf("Strpills Medicated Lozenges for Sore Throat", "", "", "", "40"),
        arrayOf("Tata Img Calcium Vitamin D", "", "", "", "30"),
        arrayOf("Foreign -XT Tablet", "", "", "", "130")
    )

    private val packageDetails = arrayOf(
        "Building and Keeping the bones & teeth strong\n" +
                "Reducing fatigue/stress and muscle pains\n" +
                "Boosting immunity and increasing resistance against infection",

        "Chromium is an essential trace mineral that plays an important role in helping insulin regulate blood glucose",

        "Provides relief from vitamin B deficiency\n" +
                "Helps in formation of red blood cells\n" +
                "Maintains healthy nervous system",

        "It promotes health as well as skin benefit.\n" +
                "It helps reduce skin damage from the harsh UVA and UVB sun rays",

        "Bolo 650 Tablet helps relieve pain and fever by blocking the release of certain chemical messengers responsible for fever and pain",

        "Helps relieve fever and bring down a high temperature\n" +
                "Suitable for people with a heart condition or high blood pressure",

        "Relieves the symptoms of a bacterial throat infection and soothes the recovery process\n" +
                "Provides a warm and comforting feeling during sore throat",

        "Reduces the risk of calcium deficiency, rickets, and osteoporosis\n" +
                "Promotes stability and flexibility of joints",

        "Helps to reduce the iron deficiency due to chronic blood loss or low intake of iron"
    )

    private lateinit var lst: ListView
    private lateinit var btnBack: Button
    private lateinit var btnGoToCart: Button
    private lateinit var sa: SimpleAdapter
    private lateinit var list: ArrayList<HashMap<String, String>>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_buy_medicine)

        lst = findViewById(R.id.listViewBM)
        btnBack = findViewById(R.id.buttonBMBack)
        btnGoToCart = findViewById(R.id.buttonBMGoToCart)

        btnBack.setOnClickListener {
            startActivity(Intent(this@BuyMedicineActivity, HomeActivity::class.java))
        }

        btnGoToCart.setOnClickListener {
            startActivity(Intent(this@BuyMedicineActivity, BuyMedicineBookActivity::class.java))
        }

        list = ArrayList()
        for (i in packages.indices) {
            val item = HashMap<String, String>()
            item["line1"] = packages[i][0]
            item["line2"] = packages[i][1]
            item["line3"] = packages[i][2]
            item["line4"] = packages[i][3]
            item["line5"] = "Total Cost: ${packages[i][4]}/-"
            list.add(item)
        }

        sa = SimpleAdapter(
            this, list,
            R.layout.multi_lines,
            arrayOf("line1", "line2", "line3", "line4", "line5"),
            intArrayOf(R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e)
        )

        lst.adapter = sa

        lst.onItemClickListener = AdapterView.OnItemClickListener { _, _, i, _ ->
            val it = Intent(this@BuyMedicineActivity, BuyMedicineDetailsActivity::class.java)
            it.putExtra("text1", packages[i][0])
            it.putExtra("text2", packageDetails[i])
            it.putExtra("text3", packages[i][4])
            startActivity(it)
        }
    }
}
