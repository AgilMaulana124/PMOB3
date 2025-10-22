package com.hp.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.hp.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var gender = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val fullName = binding.etFullName.text.toString().trim()
            val username = binding.etUsername.text.toString().trim()
            val age = binding.etAge.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()
            val confirmPassword = binding.etConfirmPassword.text.toString()

            // Gender selection
            gender = when {
                binding.rdbMale.isChecked -> "Laki-laki"
                binding.rdbFemale.isChecked -> "Perempuan"
                else -> ""
            }

            // Simple validation
            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() ||
                email.isEmpty() || gender.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()
            ) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Send data to ResultActivity
            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra(DATA_FULLNAME, fullName)
                putExtra(DATA_USERNAME, username)
                putExtra(DATA_AGE, age)
                putExtra(DATA_EMAIL, email)
                putExtra(DATA_GENDER, gender)
            }
            startActivity(intent)
        }
    }

    companion object {
        const val DATA_FULLNAME = "data_fullname"
        const val DATA_USERNAME = "data_username"
        const val DATA_AGE = "data_age"
        const val DATA_EMAIL = "data_email"
        const val DATA_GENDER = "data_gender"
    }
}
