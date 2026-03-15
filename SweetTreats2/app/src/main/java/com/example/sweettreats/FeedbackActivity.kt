package com.example.sweettreats

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class FeedbackActivity : AppCompatActivity() {

    lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feedback)

        dbHelper = DatabaseHelper(this)

        val name = findViewById<EditText>(R.id.editName)
        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val review = findViewById<EditText>(R.id.editReview)

        val submit = findViewById<Button>(R.id.btnSubmit)
        val home = findViewById<Button>(R.id.btnHome)

        submit.setOnClickListener {

            val customerName = name.text.toString()
            val rating = ratingBar.rating.toInt()
            val reviewText = review.text.toString()

            if (customerName.isEmpty() || reviewText.isEmpty()) {

                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()

            } else {

                dbHelper.insertFeedback(customerName, rating, reviewText)

                Toast.makeText(this, "Thank you for your feedback!", Toast.LENGTH_LONG).show()

                // Clear fields
                name.setText("")
                review.setText("")
                ratingBar.rating = 0f
            }
        }

        home.setOnClickListener {

            home.setOnClickListener {

                val intent = Intent(this, SplashActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}