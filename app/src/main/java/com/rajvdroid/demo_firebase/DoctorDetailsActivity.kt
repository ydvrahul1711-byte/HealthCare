package com.rajvdroid.demo_firebase

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class Database(
    context: Context?,
    name: String?,
    factory: SQLiteDatabase.CursorFactory?,
    version: Int
) : SQLiteOpenHelper(context, name, factory, version) {

    override fun onCreate(db: SQLiteDatabase) {
        val qry1 = "CREATE TABLE users (username TEXT PRIMARY KEY, email TEXT, password TEXT)"
        db.execSQL(qry1)

        val qry2 = "CREATE TABLE cart(username TEXT, product TEXT, price FLOAT, otype TEXT)"
        db.execSQL(qry2)

        val qry3 =
            "CREATE TABLE orderplace(username TEXT, fullname TEXT, address TEXT, contactno TEXT, pincode INT, date TEXT, time TEXT, amount FLOAT, otype TEXT)"
        db.execSQL(qry3)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS users")
        onCreate(db)
    }

    fun register(username: String, email: String, password: String) {
        val cv = ContentValues()
        cv.put("username", username)
        cv.put("email", email)
        cv.put("password", password)
        val db1 = writableDatabase
        val result = db1.insert("users", null, cv)
        db1.close()

        if (result == -1L) {
            println("Error inserting user data")
        }
    }

    fun login(username: String, password: String): Boolean {
        val db1 = readableDatabase
        val c = db1.rawQuery(
            "SELECT * FROM users WHERE username=? AND password=?",
            arrayOf(username, password)
        )
        val result = c.count > 0
        c.close()
        db1.close()
        return result
    }

    fun addCart(username: String, product: String, price: Float, otype: String) {
        val cv = ContentValues()
        cv.put("username", username)
        cv.put("product", product)
        cv.put("price", price)
        cv.put("otype", otype)
        val db = writableDatabase
        db.insert("cart", null, cv)
        db.close()
    }

    fun checkCart(username: String, product: String): Int {
        var result = 0
        val db = readableDatabase
        val c = db.rawQuery(
            "SELECT * FROM cart WHERE username = ? AND product = ?",
            arrayOf(username, product)
        )
        if (c.moveToFirst()) {
            result = 1
        }
        c.close()
        db.close()
        return result
    }

    fun removeCart(username: String, otype: String) {
        val db = writableDatabase
        db.delete("cart", "username=? AND otype=?", arrayOf(username, otype))
        db.close()
    }

    fun getCartData(username: String, otype: String): ArrayList<String> {
        val arr = ArrayList<String>()
        val db = readableDatabase
        val c = db.rawQuery(
            "SELECT * FROM cart WHERE username=? AND otype=?",
            arrayOf(username, otype)
        )
        if (c.moveToFirst()) {
            do {
                val product = c.getString(1)
                val price = c.getString(2)
                arr.add("$product$$price")
            } while (c.moveToNext())
        }
        c.close()
        db.close()
        return arr
    }

    fun addOrder(
        username: String,
        fullname: String,
        address: String,
        contact: String,
        pincode: Int,
        date: String,
        time: String,
        price: Float,
        otype: String
    ) {
        val cv = ContentValues()
        cv.put("username", username)
        cv.put("fullname", fullname)
        cv.put("address", address)
        cv.put("contactno", contact)
        cv.put("pincode", pincode)
        cv.put("date", date)
        cv.put("time", time)
        cv.put("amount", price)
        cv.put("otype", otype)
        val db = writableDatabase
        db.insert("orderplace", null, cv)
        db.close()
    }

    fun getOrderData(username: String): ArrayList<String> {
        val arr = ArrayList<String>()
        val db = readableDatabase
        val c = db.rawQuery("SELECT * FROM orderplace WHERE username = ?", arrayOf(username))
        if (c.moveToFirst()) {
            do {
                arr.add(
                    c.getString(1) + "$" +
                            c.getString(2) + "$" +
                            c.getString(3) + "$" +
                            c.getString(4) + "$" +
                            c.getString(5) + "$" +
                            c.getString(6) + "$" +
                            c.getString(7) + "$" +
                            c.getString(8)
                )
            } while (c.moveToNext())
        }
        c.close()
        db.close()
        return arr
    }

    fun checkAppointmentExist(
        username: String,
        fullname: String,
        address: String,
        contact: String,
        date: String,
        time: String
    ): Int {
        var result = 0
        val db = readableDatabase
        val c = db.rawQuery(
            "SELECT * FROM orderplace WHERE username = ? AND fullname = ? AND address = ? AND contactno = ? AND date = ? AND time = ?",
            arrayOf(username, fullname, address, contact, date, time)
        )
        if (c.moveToFirst()) {
            result = 1
        }
        c.close()
        db.close()
        return result
    }
}