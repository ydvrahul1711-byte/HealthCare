package com.rajvdroid.demo_firebase



import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegistrationActivity : AppCompatActivity() {

    private lateinit var edUsername: EditText
    private lateinit var edEmail: EditText
    private lateinit var edPassword: EditText
    private lateinit var edConfirm: EditText
    private lateinit var btnRegister: Button
    private lateinit var tvLogin: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        edUsername = findViewById(R.id.editTextBMBPinCode)
        edEmail = findViewById(R.id.editTextBMBContact)
        edPassword = findViewById(R.id.editTextBMBAddress)
        edConfirm = findViewById(R.id.editTextAppFees)
        btnRegister = findViewById(R.id.buttonBMBBooking)
        tvLogin = findViewById(R.id.textViewExistingUser)

        tvLogin.setOnClickListener {
            startActivity(Intent(this@RegistrationActivity, LoginActivity::class.java))
        }

        btnRegister.setOnClickListener {
            val username = edUsername.text.toString().trim()
            val email = edEmail.text.toString().trim()
            val password = edPassword.text.toString().trim()
            val confirmPassword = edConfirm.text.toString().trim()

            val db = Database(applicationContext, "healthcare", null, 1)

            when {
                username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() -> {
                    Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show()
                }
                password != confirmPassword -> {
                    Toast.makeText(this, "Password and Confirm Password didn't match", Toast.LENGTH_SHORT).show()
                }
                !isValid(password) -> {
                    Toast.makeText(
                        this,
                        "Password must contain at least 8 characters with letters, digits, and special symbols",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                else -> {
                    db.register(username, email, password)
                    Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@RegistrationActivity, LoginActivity::class.java))
                    finish()
                }
            }
        }
    }

    companion object {
        fun isValid(password: String): Boolean {
            if (password.length < 8) return false

            var hasLetter = false
            var hasDigit = false
            var hasSpecial = false

            for (c in password) {
                when {
                    c.isLetter() -> hasLetter = true
                    c.isDigit() -> hasDigit = true
                    c in '!'..'.' || c == '@' -> hasSpecial = true
                }
            }

            return hasLetter && hasDigit && hasSpecial
        }
    }
}