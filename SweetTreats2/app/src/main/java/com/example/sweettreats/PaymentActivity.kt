package com.example.sweettreats

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class PaymentActivity : AppCompatActivity() {

    lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        dbHelper = DatabaseHelper(this)

        val radioCash = findViewById<RadioButton>(R.id.radioCash)
        val radioQR = findViewById<RadioButton>(R.id.radioQR)
        val radioCard = findViewById<RadioButton>(R.id.radioCard)

        val qrImage = findViewById<ImageView>(R.id.qrImage)
        val cardLayout = findViewById<LinearLayout>(R.id.cardLayout)

        val payBtn = findViewById<Button>(R.id.btnPayNow)

        radioQR.setOnClickListener {
            qrImage.visibility = View.VISIBLE
            cardLayout.visibility = View.GONE
        }

        radioCard.setOnClickListener {
            cardLayout.visibility = View.VISIBLE
            qrImage.visibility = View.GONE
        }

        radioCash.setOnClickListener {
            qrImage.visibility = View.GONE
            cardLayout.visibility = View.GONE
        }

        payBtn.setOnClickListener {

            val method = when {
                radioCash.isChecked -> "Cash"
                radioQR.isChecked -> "UPI"
                radioCard.isChecked -> "Card"
                else -> ""
            }

            if (method == "") {

                Toast.makeText(this,"Please select payment method",Toast.LENGTH_SHORT).show()

            } else {

                dbHelper.moveCartToPayment(method)

                Toast.makeText(this,"Payment Successful!",Toast.LENGTH_LONG).show()

                // OPEN FEEDBACK PAGE
                val intent = Intent(this, FeedbackActivity::class.java)
                startActivity(intent)

                finish()
            }
        }
    }
}