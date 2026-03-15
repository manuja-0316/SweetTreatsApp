package com.example.sweettreats

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    lateinit var dbHelper: DatabaseHelper
    lateinit var cartLayout: LinearLayout
    lateinit var totalText: TextView
    lateinit var paymentBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        dbHelper = DatabaseHelper(this)

        cartLayout = findViewById(R.id.cartItemsLayout)
        totalText = findViewById(R.id.txtTotal)
        paymentBtn = findViewById(R.id.btnPayment)

        loadCartItems()

        paymentBtn.setOnClickListener {
            startActivity(Intent(this, PaymentActivity::class.java))
        }
    }

    @SuppressLint("SetTextI18n")
    private fun loadCartItems() {

        val cursor = dbHelper.getCartItems()

        if (cursor.moveToFirst()) {
            do {

                val name = cursor.getString(cursor.getColumnIndexOrThrow("productName"))
                val price = cursor.getInt(cursor.getColumnIndexOrThrow("price"))
                val quantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"))
                val total = cursor.getInt(cursor.getColumnIndexOrThrow("total"))

                val itemText = TextView(this)
                itemText.text = "$name  ₹$price x $quantity = ₹$total"
                itemText.textSize = 18f

                cartLayout.addView(itemText)

            } while (cursor.moveToNext())
        }

        cursor.close()

        val totalAmount = dbHelper.getCartTotal()
        totalText.text = "Grand Total: ₹$totalAmount"
    }
}