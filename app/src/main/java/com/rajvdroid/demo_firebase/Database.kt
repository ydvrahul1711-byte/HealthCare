package com.rajvdroid.demo_firebase

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class DoctorDetailsActivity : AppCompatActivity() {

    // Doctor details data
    private val doctor_detail1 = arrayOf(
        arrayOf("Doctor Name: Ballu Sharma", "Near Shahdra Market Agra: Agra", "Exp: 5 years", "Mobile: 7830285684", "680"),
        arrayOf("Doctor Name: Chetan Sharma", "Near Shahdra Market Agra: Gurgaon", "Exp: 3 years", "Mobile: 8445007454", "903"),
        arrayOf("Doctor Name: Neha Sharma", "Near Shahdra Market Agra: Mathura", "Exp: 2 years", "Mobile: 9030285634", "380"),
        arrayOf("Doctor Name: Thakurdas Sharma", "Near Shahdra Market Agra: Agra", "Exp: 3 years", "Mobile: 7930285634", "580"),
        arrayOf("Doctor Name: Divya Sharma", "Near Shahdra Market Agra: Noida", "Exp: 2 years", "Mobile: 9030287884", "800")
    )

    // For now, sabhi same data use kar rahe ho
    private val doctor_detail2 = doctor_detail1
    private val doctor_detail3 = doctor_detail1
    private val doctor_detail4 = doctor_detail1
    private val doctor_detail5 = doctor_detail1

    lateinit var tv: TextView
    lateinit var btn: Button
    private var doctor_details = arrayOf<Array<String>>()
    private var list: ArrayList<HashMap<String, String>> = ArrayList()
    lateinit var sa: SimpleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_details)

        tv = findViewById(R.id.textViewODTitle)
        btn = findViewById(R.id.buttonBMGoToCart)

        val title = intent.getStringExtra("title")
        tv.text = title

        // Select doctor details based on title
        doctor_details = when (title) {
            "Family Physician" -> doctor_detail1
            "Dietician" -> doctor_detail2
            "Dentist" -> doctor_detail3
            "Surgeon" -> doctor_detail4
            else -> doctor_detail5
        }

        // Back button -> go to FindDoctorActivity
        btn.setOnClickListener {
            startActivity(Intent(this@DoctorDetailsActivity, FindDoctorActivity::class.java))
        }

        // Add doctor details to list
        for (i in doctor_details.indices) {
            val item = HashMap<String, String>()
            item["line1"] = doctor_details[i][0]
            item["line2"] = doctor_details[i][1]
            item["line3"] = doctor_details[i][2]
            item["line4"] = doctor_details[i][3]
            item["line5"] = "Cons Fees: " + doctor_details[i][4] + "/-"
            list.add(item)
        }

        // Adapter setup
        sa = SimpleAdapter(
            this, list,
            R.layout.multi_lines,
            arrayOf("line1", "line2", "line3", "line4", "line5"),
            intArrayOf(R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e)
        )

        val lst: ListView = findViewById(R.id.listViewHA)
        lst.adapter = sa

        // On doctor selection -> open BookAppointmentActivity
        lst.onItemClickListener = AdapterView.OnItemClickListener { _, _, i, _ ->
            val intent = Intent(this@DoctorDetailsActivity, BookAppointmentActivity::class.java)
            intent.putExtra("text1", title)
            intent.putExtra("text2", doctor_details[i][0]) // Name
            intent.putExtra("text3", doctor_details[i][1]) // Address
            intent.putExtra("text4", doctor_details[i][3]) // Mobile
            intent.putExtra("text5", doctor_details[i][4]) // Fees
            startActivity(intent)
        }
    }
}
