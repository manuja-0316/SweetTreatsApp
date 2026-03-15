package com.example.sweettreats

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class LoginSelectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_selection)

        val btnCustomer = findViewById<Button>(R.id.btnCustomer)
        val btnAdmin = findViewById<Button>(R.id.btnAdmin)

        btnCustomer.setOnClickListener {
            startActivity(Intent(this, CustomerLoginActivity::class.java))
        }

        btnAdmin.setOnClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
        }
    }
}