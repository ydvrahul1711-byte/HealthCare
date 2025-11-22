package com.rajvdroid.demo_firebase



import android.app.AlertDialog
import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.*
import kotlin.collections.ArrayList
import kotlin.collections.HashMap

class CardBuyMedicineActivity : AppCompatActivity() {

    private lateinit var sa: SimpleAdapter
    private lateinit var tvTotal: TextView
    private lateinit var lst: ListView
    private lateinit var datePickerDialog: DatePickerDialog
    private lateinit var dateButton: Button
    private lateinit var btnCheckout: Button
    private lateinit var btnBack: Button
    private var packages: Array<Array<String?>> = arrayOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_card_buy_medicine)

        dateButton = findViewById(R.id.buttonBMCartDatePicker)
        btnCheckout = findViewById(R.id.buttonBMCartCheckOut)
        btnBack = findViewById(R.id.buttonHABack)
        tvTotal = findViewById(R.id.textViewBMCartTotalPrice)
        lst = findViewById(R.id.listViewHA)

        val sharedPreferences: SharedPreferences =
            getSharedPreferences("shared_prefs", Context.MODE_PRIVATE)
        val username = sharedPreferences.getString("username", "") ?: ""

        val db = Database(applicationContext, "healthcare", null, 1)

        var totalAmount = 0f
        val dbData = db.getCartData(username, "medicine")

        packages = Array(dbData.size) { Array<String?>(5) { "" } }

        for (i in dbData.indices) {
            val arrData = dbData[i].toString()
            val strData = arrData.split(Regex("\\$"))
            packages[i][0] = strData[0]
            packages[i][4] = "Cost:" + strData[1] + "/-"
            totalAmount += strData[1].toFloat()
        }

        tvTotal.text = "Total Cost: $totalAmount"

        val list: ArrayList<HashMap<String, String>> = ArrayList()
        for (i in packages.indices) {
            val item = HashMap<String, String>()
            item["line1"] = packages[i][0] ?: ""
            item["line2"] = packages[i][1] ?: ""
            item["line3"] = packages[i][2] ?: ""
            item["line4"] = packages[i][3] ?: ""
            item["line5"] = packages[i][4] ?: ""
            list.add(item)
        }

        sa = SimpleAdapter(
            this, list,
            R.layout.multi_lines,
            arrayOf("line1", "line2", "line3", "line4", "line5"),
            intArrayOf(R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e)
        )
        lst.adapter = sa

        btnBack.setOnClickListener {
            startActivity(Intent(this@CardBuyMedicineActivity, BuyMedicineActivity::class.java))
        }

        btnCheckout.setOnClickListener {
            val selectedDate = dateButton.text.toString()
            if (selectedDate == "Select Date") {
                AlertDialog.Builder(this@CardBuyMedicineActivity)
                    .setTitle("Error")
                    .setMessage("Please select a date for delivery.")
                    .setPositiveButton("OK", null)
                    .show()
            } else {
                val intent = Intent(this@CardBuyMedicineActivity, BuyMedicineBookActivity::class.java)
                intent.putExtra("price", tvTotal.text.toString())
                intent.putExtra("date", selectedDate)
                startActivity(intent)
            }
        }

        initDatePicker()
        dateButton.setOnClickListener { datePickerDialog.show() }
    }

    private fun initDatePicker() {
        val cal = Calendar.getInstance()
        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH)
        val day = cal.get(Calendar.DAY_OF_MONTH)

        datePickerDialog = DatePickerDialog(
            this,
            { _, year1, month1, dayOfMonth ->
                val displayMonth = month1 + 1
                dateButton.text = "$dayOfMonth/$displayMonth/$year1"
            },
            year, month, day
        )
    }
}