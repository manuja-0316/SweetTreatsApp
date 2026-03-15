package com.example.sweettreats

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "SweetTreatsDB", null, 3) {

    override fun onCreate(db: SQLiteDatabase) {

        // Feedback table
        db.execSQL(
            "CREATE TABLE feedback(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "customerName TEXT," +
                    "rating INTEGER," +
                    "review TEXT)"
        )

        // Payments table
        db.execSQL(
            "CREATE TABLE tblPayments(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "productName TEXT," +
                    "price INTEGER," +
                    "quantity INTEGER," +
                    "amount INTEGER," +
                    "method TEXT," +
                    "date TEXT)"
        )

        // Customer table
        db.execSQL(
            "CREATE TABLE customers(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT," +
                    "email TEXT," +
                    "password TEXT)"
        )

        // Products table
        db.execSQL(
            "CREATE TABLE products(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT," +
                    "category TEXT," +
                    "price INTEGER)"
        )

        // Cart table
        db.execSQL(
            "CREATE TABLE cart(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "productName TEXT," +
                    "price INTEGER," +
                    "quantity INTEGER," +
                    "total INTEGER)"
        )

        insertDefaultProducts(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {

        db.execSQL("DROP TABLE IF EXISTS customers")
        db.execSQL("DROP TABLE IF EXISTS products")
        db.execSQL("DROP TABLE IF EXISTS cart")
        db.execSQL("DROP TABLE IF EXISTS tblPayments")
        db.execSQL("DROP TABLE IF EXISTS feedback")

        onCreate(db)
    }

    // Insert feedback
    fun insertFeedback(name: String, rating: Int, review: String) {

        val db = this.writableDatabase

        val values = ContentValues()
        values.put("customerName", name)
        values.put("rating", rating)
        values.put("review", review)

        db.insert("feedback", null, values)
    }

    // Move cart items to payment table
    fun moveCartToPayment(method: String) {

        val db = this.writableDatabase

        val cursor = db.rawQuery("SELECT * FROM cart", null)

        if (cursor.moveToFirst()) {

            do {

                val name = cursor.getString(cursor.getColumnIndexOrThrow("productName"))
                val price = cursor.getInt(cursor.getColumnIndexOrThrow("price"))
                val qty = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"))

                val amount = price * qty

                val values = ContentValues()
                values.put("productName", name)
                values.put("price", price)
                values.put("quantity", qty)
                values.put("amount", amount)
                values.put("method", method)
                values.put(
                    "date",
                    java.text.SimpleDateFormat("yyyy-MM-dd")
                        .format(java.util.Date())
                )

                db.insert("tblPayments", null, values)

            } while (cursor.moveToNext())
        }

        cursor.close()

        // Clear cart
        db.execSQL("DELETE FROM cart")
    }

    // Insert default products
    private fun insertDefaultProducts(db: SQLiteDatabase) {

        val products = listOf(
            Triple("Chocolate Ice Cream", "IceCream", 80),
            Triple("Vanilla Ice Cream", "IceCream", 70),
            Triple("Strawberry Ice Cream", "IceCream", 90),
            Triple("Black Forest Cake", "Cake", 450),
            Triple("Chocolate Cake", "Cake", 400),
            Triple("Ice Cream + Cake Combo", "Combo", 550),
            Triple("Family Combo Pack", "Combo", 900),
            Triple("Special Sundae", "Special", 150)
        )

        for (product in products) {

            val values = ContentValues()
            values.put("name", product.first)
            values.put("category", product.second)
            values.put("price", product.third)

            db.insert("products", null, values)
        }
    }

    // Get products by category
    fun getProductsByCategory(category: String): Cursor {

        val db = this.readableDatabase

        return db.rawQuery(
            "SELECT * FROM products WHERE category = ?",
            arrayOf(category)
        )
    }

    // Add to cart
    fun addToCart(name: String, price: Int, quantity: Int) {

        val db = this.writableDatabase

        val total = price * quantity

        val values = ContentValues()
        values.put("productName", name)
        values.put("price", price)
        values.put("quantity", quantity)
        values.put("total", total)

        db.insert("cart", null, values)
    }

    // Get cart items
    fun getCartItems(): Cursor {

        val db = this.readableDatabase
        return db.rawQuery("SELECT * FROM cart", null)
    }

    // Get cart total
    fun getCartTotal(): Int {

        val db = this.readableDatabase

        val cursor = db.rawQuery("SELECT SUM(total) FROM cart", null)

        var total = 0

        if (cursor.moveToFirst()) {
            total = cursor.getInt(0)
        }

        cursor.close()

        return total
    }

    // Clear cart
    fun clearCart() {

        val db = this.writableDatabase
        db.execSQL("DELETE FROM cart")
    }
}