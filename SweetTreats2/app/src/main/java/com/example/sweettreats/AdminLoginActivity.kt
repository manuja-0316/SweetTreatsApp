package com.example.sweettreats

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AdminLoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_login)

        val loginBtn = findViewById<Button>(R.id.adminLoginBtn)

        loginBtn.setOnClickListener {
            Toast.makeText(this, "Admin Login Successful", Toast.LENGTH_SHORT).show()
        }
    }
}