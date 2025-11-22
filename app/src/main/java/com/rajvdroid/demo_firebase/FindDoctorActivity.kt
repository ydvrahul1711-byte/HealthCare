package com.rajvdroid.demo_firebase

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class  FindDoctorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_find_doctor)

        val exit: CardView = findViewById(R.id.cardFDBack)
        exit.setOnClickListener {
            startActivity(Intent(this@FindDoctorActivity, MainActivity::class.java))
        }

        val familyPhysician: CardView = findViewById(R.id.cardFDFamilyPhysician)
        familyPhysician.setOnClickListener {
            val it = Intent(this@FindDoctorActivity, DoctorDetailsActivity::class.java)
            it.putExtra("title", "Family Physician")
            startActivity(it)
        }

        val dietician: CardView = findViewById(R.id.cardFDDietician)
        dietician.setOnClickListener {
            val it = Intent(this@FindDoctorActivity, DoctorDetailsActivity::class.java)
            it.putExtra("title", "Dietician")
            startActivity(it)
        }

        val dentist: CardView = findViewById(R.id.cardFDDentist)
        dentist.setOnClickListener {
            val it = Intent(this@FindDoctorActivity, DoctorDetailsActivity::class.java)
            it.putExtra("title", "Dentist")
            startActivity(it)
        }

        val surgeon: CardView = findViewById(R.id.cardFDSurgeon)
        surgeon.setOnClickListener {
            val it = Intent(this@FindDoctorActivity, DoctorDetailsActivity::class.java)
            it.putExtra("title", "Surgeon")
            startActivity(it)
        }

        val cardiologist: CardView = findViewById(R.id.cardFDCardiologist)
        cardiologist.setOnClickListener {
            val it = Intent(this@FindDoctorActivity, DoctorDetailsActivity::class.java)
            it.putExtra("title", "Cardiologist")
            startActivity(it)
        }

        val btnBack: CardView = findViewById(R.id.cardFDBack)
        btnBack.setOnClickListener {
            startActivity(Intent(this@FindDoctorActivity, HomeActivity::class.java))
        }
    }
}