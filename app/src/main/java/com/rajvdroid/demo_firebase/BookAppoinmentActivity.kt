package com.rajvdroid.demo_firebase

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BookAppointmentActivity : AppCompatActivity() {

    lateinit var tvTitle: TextView
    lateinit var etFullName: EditText
    lateinit var etAddress: EditText
    lateinit var etContact: EditText
    lateinit var etFees: EditText
    lateinit var dateButton: Button
    lateinit var timeButton: Button
    lateinit var btnBook: Button
    lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_appoinment)

        // Init views (IDs must match with XML)
        tvTitle = findViewById(R.id.textViewAppTitle)
        etFullName = findViewById(R.id.editTextBMBPinCode)
        etAddress = findViewById(R.id.editTextBMBContact)
        etContact = findViewById(R.id.editTextBMBAddress)
        etFees = findViewById(R.id.editTextAppFees)
        dateButton = findViewById(R.id.buttonBMCartDatePicker)
        timeButton = findViewById(R.id.buttonAppTime)
        btnBook = findViewById(R.id.buttonBMBBooking)
        btnBack = findViewById(R.id.buttonHABack)

        // Get intent data from DoctorDetailsActivity
        val title = intent.getStringExtra("text1") ?: ""
        val fullName = intent.getStringExtra("text2") ?: ""
        val address = intent.getStringExtra("text3") ?: ""
        val contact = intent.getStringExtra("text4") ?: ""
        val fees = intent.getStringExtra("text5") ?: ""

        // Show details on screen
        tvTitle.text = title
        etFullName.setText(fullName)
        etAddress.setText(address)
        etContact.setText(contact)
        etFees.setText(fees)

        btnBook.setOnClickListener {
            val db = Database(applicationContext, "healthcare", null, 1)
            val sharedPreferences: SharedPreferences =
                getSharedPreferences("shared_prefs", MODE_PRIVATE)
            val username = sharedPreferences.getString("username", "") ?: ""

            val date = dateButton.text.toString()
            val time = timeButton.text.toString()

            if (date.isEmpty() || time.isEmpty()) {
                Toast.makeText(this, "Please select date and time", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // check appointment already exists
            if (db.checkAppointmentExist(username, "$title => $fullName", address, contact, date, time) == 1) {
                Toast.makeText(applicationContext, "Appointment already booked", Toast.LENGTH_SHORT).show()
            } else {
                db.addOrder(
                    username,
                    "$title => $fullName",
                    address,
                    contact,
                    0,
                    date,
                    time,
                    fees.toFloat(),
                    "appointment"
                )
                Toast.makeText(applicationContext, "Appointment booked successfully", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@BookAppointmentActivity, HomeActivity::class.java))
            }
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
