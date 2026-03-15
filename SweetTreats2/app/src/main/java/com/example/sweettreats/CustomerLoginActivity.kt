

package com.example.sweettreats

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CustomerLoginActivity : AppCompatActivity() {

    lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_customer_login)

        dbHelper = DatabaseHelper(this)

        val email = findViewById<EditText>(R.id.customerEmail)
        val password = findViewById<EditText>(R.id.customerPassword)
        val loginBtn = findViewById<Button>(R.id.customerLoginBtn)
        val registerText = findViewById<TextView>(R.id.registerText)

        // LOGIN BUTTON
        loginBtn.setOnClickListener {

            val emailText = email.text.toString()
            val passText = password.text.toString()

            if (emailText.isEmpty() || passText.isEmpty()) {

                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()

            } else {

                val db = dbHelper.readableDatabase

                val cursor = db.rawQuery(
                    "SELECT * FROM customers WHERE email=? AND password=?",
                    arrayOf(emailText, passText)
                )

                if (cursor.count > 0) {

                    Toast.makeText(this, "Customer Login Successful", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, CustomerMenuActivity::class.java)
                    startActivity(intent)

                    finish()

                } else {

                    Toast.makeText(this, "Invalid Email or Password", Toast.LENGTH_SHORT).show()

                }

                cursor.close()
            }
        }

        // REGISTER TEXT
        registerText.setOnClickListener {

            startActivity(Intent(this, RegisterActivity::class.java))

        }
    }
}