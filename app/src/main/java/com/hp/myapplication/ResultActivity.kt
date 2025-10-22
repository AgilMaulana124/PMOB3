package com.hp.myapplication

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.hp.myapplication.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fullName = intent.getStringExtra(MainActivity.DATA_FULLNAME)
        val username = intent.getStringExtra(MainActivity.DATA_USERNAME)
        val age = intent.getStringExtra(MainActivity.DATA_AGE)
        val email = intent.getStringExtra(MainActivity.DATA_EMAIL)
        val gender = intent.getStringExtra(MainActivity.DATA_GENDER)

        binding.apply {
            tvFullName.text = "Full Name: $fullName"
            tvUsername.text = "Username: $username"
            tvAge.text = "Age: $age"
            tvEmail.text = "Email: $email"
            tvGender.text = "Gender: $gender"

            // Optional color styling
            tvGender.setTextColor(
                when (gender) {
                    "Laki-laki" -> Color.BLUE
                    "Perempuan" -> Color.MAGENTA
                    else -> Color.BLACK
                }
            )
        }
    }
}
