package com.example.sweettreats

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        dbHelper = DatabaseHelper(this)

        val nameInput = findViewById<EditText>(R.id.nameInput)
        val emailInput = findViewById<EditText>(R.id.emailInput)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val registerBtn = findViewById<Button>(R.id.registerBtn)

        registerBtn.setOnClickListener {

            val name = nameInput.text.toString()
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {

                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()

            } else {

                val db = dbHelper.writableDatabase

                val query = "INSERT INTO customers (name,email,password) VALUES (?,?,?)"

                val statement = db.compileStatement(query)

                statement.bindString(1, name)
                statement.bindString(2, email)
                statement.bindString(3, password)

                statement.executeInsert()

                Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()

                nameInput.text.clear()
                emailInput.text.clear()
                passwordInput.text.clear()
            }
        }
    }
}