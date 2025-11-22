package com.rajvdroid.demo_firebase



import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.SimpleAdapter
import androidx.appcompat.app.AppCompatActivity

class OrderDetailsActivity : AppCompatActivity() {

    private var orderDetails = arrayOf<Array<String>>()

    private lateinit var lst: ListView
    private lateinit var btnBack: Button
    private lateinit var sa: SimpleAdapter
    private lateinit var list: ArrayList<HashMap<String, String>>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_details)

        btnBack = findViewById(R.id.buttonBMBack)
        lst = findViewById(R.id.listViewBM)

        btnBack.setOnClickListener {
            startActivity(Intent(this@OrderDetailsActivity, HomeActivity::class.java))
        }

        val db = Database(applicationContext, "healthcare", null, 1)
        val sharedPreferences: SharedPreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE)
        val username = sharedPreferences.getString("username", "").toString()
        val dbData = db.getOrderData(username)

        orderDetails = Array(dbData.size) { Array(5) { "" } }

        for (i in dbData.indices) {
            val arrData = dbData[i].toString()
            val strData = arrData.split("$")

            orderDetails[i][0] = strData[0] // Name
            orderDetails[i][1] = strData[1] // Other info
            orderDetails[i][2] = "Rs,${strData[6]}" // Price
            orderDetails[i][3] = if (strData[7] == "medicine") {
                "Del:${strData[4]}"
            } else {
                "Del:${strData[4]} ${strData[5]}"
            }
            orderDetails[i][4] = strData[7] // Type
        }

        list = ArrayList()
        for (i in orderDetails.indices) {
            val item = HashMap<String, String>()
            item["line1"] = orderDetails[i][0]
            item["line2"] = orderDetails[i][1]
            item["line3"] = orderDetails[i][2]
            item["line4"] = orderDetails[i][3]
            item["line5"] = orderDetails[i][4]
            list.add(item)
        }

        sa = SimpleAdapter(
            this,
            list,
            R.layout.multi_lines,
            arrayOf("line1", "line2", "line3", "line4", "line5"),
            intArrayOf(R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e)
        )

        lst.adapter = sa
    }
}
