
package com.example.sweettreats

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
class CustomerMenuActivity : AppCompatActivity() {

    lateinit var dbHelper: DatabaseHelper
    lateinit var productLayout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_customer_menu)

        dbHelper = DatabaseHelper(this)

        productLayout = findViewById(R.id.productListLayout)

        val cartBtn = findViewById<Button>(R.id.btnCart)
        val iceCreamBtn = findViewById<Button>(R.id.btnIceCream)
        val cakeBtn = findViewById<Button>(R.id.btnCake)
        val comboBtn = findViewById<Button>(R.id.btnCombo)
        val specialBtn = findViewById<Button>(R.id.btnSpecial)

        // OPEN CART PAGE
        cartBtn.setOnClickListener {
            val intent = Intent(this@CustomerMenuActivity, CartActivity::class.java)
            startActivity(intent)
        }

        // CATEGORY BUTTONS
        iceCreamBtn.setOnClickListener { loadProducts("IceCream") }
        cakeBtn.setOnClickListener { loadProducts("Cake") }
        comboBtn.setOnClickListener { loadProducts("Combo") }
        specialBtn.setOnClickListener { loadProducts("Special") }
    }

    @SuppressLint("SetTextI18n")
    private fun loadProducts(category: String) {

        productLayout.removeAllViews()

        val cursor = dbHelper.getProductsByCategory(category)

        if (cursor.moveToFirst()) {

            do {

                val name = cursor.getString(cursor.getColumnIndexOrThrow("name"))
                val price = cursor.getInt(cursor.getColumnIndexOrThrow("price"))

                val layout = LinearLayout(this)
                layout.orientation = LinearLayout.VERTICAL
                layout.setPadding(0, 20, 0, 20)

                val nameText = TextView(this)
                nameText.text = name
                nameText.textSize = 18f

                val priceText = TextView(this)
                priceText.text = "Price: ₹$price"

                val qtyBox = EditText(this)
                qtyBox.hint = "Enter Quantity"
                qtyBox.inputType = android.text.InputType.TYPE_CLASS_NUMBER

                val addBtn = Button(this)
                addBtn.text = "Add To Cart"

                addBtn.setOnClickListener {

                    val qtyText = qtyBox.text.toString()

                    if (qtyText.isEmpty()) {

                        Toast.makeText(this, "Enter quantity", Toast.LENGTH_SHORT).show()

                    } else {

                        val quantity = qtyText.toInt()

                        dbHelper.addToCart(name, price, quantity)

                        Toast.makeText(
                            this,
                            "$name added to cart",
                            Toast.LENGTH_SHORT
                        ).show()

                        qtyBox.setText("")
                    }
                }

                layout.addView(nameText)
                layout.addView(priceText)
                layout.addView(qtyBox)
                layout.addView(addBtn)

                productLayout.addView(layout)

            } while (cursor.moveToNext())
        }
        cursor.close()

    }
}

