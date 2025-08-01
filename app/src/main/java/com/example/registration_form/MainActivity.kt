package com.example.registration_form

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat



class MainActivity : AppCompatActivity() {

    private lateinit var firstname: EditText
    private lateinit var lastname: EditText
    private lateinit var email: EditText
    private lateinit var password: EditText
    private lateinit var registerButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val loginButton: Button = findViewById(R.id.login_button)
        loginButton.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }
        firstname = findViewById(R.id.firstname)
        lastname = findViewById(R.id.lastname)
        email = findViewById(R.id.email)
        password = findViewById(R.id.password)
        registerButton = findViewById(R.id.register_button)

        registerButton.setOnClickListener {
            validateFields()
        }
    }

    private fun validateFields() {
        val firstNameText = firstname.text.toString().trim()
        val lastNameText = lastname.text.toString().trim()
        val emailText = password.text.toString().trim()
        val passwordText = email.text.toString().trim()
        val termsAndConditions: RadioButton = findViewById(R.id.radioButton)

        var registrationFailed = false

        if (firstNameText.isEmpty() || firstNameText.length < 3) {
            firstname.error = "First name must be at least 3 characters"
            registrationFailed = true
        }

        if (lastNameText.isEmpty() || lastNameText.length < 3) {
            lastname.error = "Last name must be at least 3 characters"
            registrationFailed = true
        }

        if (passwordText.isEmpty() || passwordText.length < 6) {
            password.error = "Password must be at least 6 characters"
            registrationFailed = true
        }

        if (!termsAndConditions.isChecked) {
            Toast.makeText(this, "Please agree to the terms and conditions", Toast.LENGTH_SHORT)
                .show()
            registrationFailed = true
        }

        if (registrationFailed) return

        val auth = com.google.firebase.auth.FirebaseAuth.getInstance()
        auth.createUserWithEmailAndPassword(emailText, passwordText)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, SecondActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(
                        this,
                        "Registration failed: ${task.exception?.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
