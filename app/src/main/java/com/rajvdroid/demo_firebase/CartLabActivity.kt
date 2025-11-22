package com.rajvdroid.demo_firebase
import android.app.AlertDialog
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.DatePicker
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.TextView
import android.widget.TimePicker
import androidx.appcompat.app.AppCompatActivity
import java.util.*
import kotlin.collections.ArrayList
import kotlin.collections.HashMap

class CartLabActivity : AppCompatActivity() {

    private lateinit var item: HashMap<String, String>
    private lateinit var list: ArrayList<HashMap<String, String>>
    private lateinit var sa: SimpleAdapter
    private lateinit var tvTotal: TextView
    private lateinit var lst: ListView
    private lateinit var datePickerDialog: DatePickerDialog
    private lateinit var timePickerDialog: TimePickerDialog
    private lateinit var dateButton: Button
    private lateinit var timeButton: Button
    private lateinit var btnCheckOut: Button
    private lateinit var btnBack: Button
    private var packages: Array<Array<String>> = arrayOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart_lab)

        // Initialize views
        dateButton = findViewById(R.id.buttonBMCartDatePicker)
        timeButton = findViewById(R.id.buttonCartTimePicker)
        btnCheckOut = findViewById(R.id.buttonBMCartCheckOut)
        btnBack = findViewById(R.id.buttonHABack)
        tvTotal = findViewById(R.id.textViewBMCartTotalPrice)
        lst = findViewById(R.id.listViewHA)

        val sharedPreferences: SharedPreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE)
        val username: String = sharedPreferences.getString("username", "") ?: ""

        val db = Database(applicationContext, "healthcare", null, 1)

        var totalAmount = 0f
        val dbData: ArrayList<String> = db.getCartData(username, "lab")

        packages = Array(dbData.size) { Array(5) { "" } }

        for (i in dbData.indices) {
            val arrData = dbData[i]
            val strData = arrData.split("\\$".toRegex()).toTypedArray()
            packages[i][0] = strData[0]
            packages[i][4] = "Cost:${strData[1]}/-"
            totalAmount += strData[1].toFloat()
        }

        tvTotal.text = "Total Cost:$totalAmount"

        list = ArrayList()
        for (i in packages.indices) {
            item = HashMap()
            item["line1"] = packages[i][0]
            item["line2"] = packages[i][1]
            item["line3"] = packages[i][2]
            item["line4"] = packages[i][3]
            item["line5"] = packages[i][4]
            list.add(item)
        }

        sa = SimpleAdapter(
            this, list,
            R.layout.multi_lines,
            arrayOf("line1", "line2", "line3", "line4", "line5"),
            intArrayOf(R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e)
        )
        lst.adapter = sa

        // Set onClickListeners
        btnBack.setOnClickListener {
            startActivity(Intent(this@CartLabActivity, LabTestActivity::class.java))
        }

        btnCheckOut.setOnClickListener {
            val selectedDate = dateButton.text.toString()
            val selectedTime = timeButton.text.toString()
            if (selectedDate == "Select Date" || selectedTime == "Select Time") {
                AlertDialog.Builder(this@CartLabActivity)
                    .setTitle("Error")
                    .setMessage("Please select both date and time for the lab test.")
                    .setPositiveButton("OK", null)
                    .show()
            } else {
                AlertDialog.Builder(this@CartLabActivity)
                    .setTitle("Lab Test Scheduled")
                    .setMessage("Your lab test is scheduled on $selectedDate at $selectedTime")
                    .setPositiveButton("OK", null)
                    .show()

                // Or start booking activity
                // val intent = Intent(this, LabTestBookActivity::class.java)
                // intent.putExtra("price", tvTotal.text.toString())
                // intent.putExtra("date", selectedDate)
                // intent.putExtra("time", selectedTime)
                // startActivity(intent)
            }
        }

        // Initialize DatePicker
        initDatePicker()
        dateButton.setOnClickListener { datePickerDialog.show() }

        // Initialize TimePicker
        initTimePicker()
        timeButton.setOnClickListener { timePickerDialog.show() }
    }

    private fun initDatePicker() {
        val dateSetListener = DatePickerDialog.OnDateSetListener { _: DatePicker, year: Int, month: Int, day: Int ->
            val m = month + 1
            dateButton.text = "$day/$m/$year"
        }
        val cal = Calendar.getInstance()
        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH)
        val day = cal.get(Calendar.DAY_OF_MONTH)

        datePickerDialog = DatePickerDialog(
            this,
            AlertDialog.THEME_HOLO_DARK,
            dateSetListener,
            year,
            month,
            day
        )
        datePickerDialog.datePicker.minDate = cal.timeInMillis
    }

    private fun initTimePicker() {
        val timeSetListener = TimePickerDialog.OnTimeSetListener { _: TimePicker, hour: Int, minute: Int ->
            timeButton.text = String.format("%02d:%02d", hour, minute)
        }
        val cal = Calendar.getInstance()
        val hrs = cal.get(Calendar.HOUR_OF_DAY)
        val mins = cal.get(Calendar.MINUTE)

        timePickerDialog = TimePickerDialog(
            this,
            AlertDialog.THEME_HOLO_DARK,
            timeSetListener,
            hrs,
            mins,
            true
        )
    }
}