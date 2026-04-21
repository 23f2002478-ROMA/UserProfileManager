package com.example.userprofilemanager

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var etName: EditText
    lateinit var etAge: EditText
    lateinit var cbLogin: CheckBox
    lateinit var btnSave: Button
    lateinit var btnLoad: Button
    lateinit var btnUpdate: Button
    lateinit var btnDelete: Button
    lateinit var btnClear: Button

    lateinit var sharedPref: SharedPreferences
    lateinit var editor: SharedPreferences.Editor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Views
        etName = findViewById(R.id.etName)
        etAge = findViewById(R.id.etAge)
        cbLogin = findViewById(R.id.cbLogin)

        btnSave = findViewById(R.id.btnSave)
        btnLoad = findViewById(R.id.btnLoad)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnDelete = findViewById(R.id.btnDelete)
        btnClear = findViewById(R.id.btnClear)

        // SharedPreferences
        sharedPref = getSharedPreferences("UserData", Context.MODE_PRIVATE)
        editor = sharedPref.edit()

        // SAVE DATA
        btnSave.setOnClickListener {
            val name = etName.text.toString()
            val age = etAge.text.toString().toIntOrNull() ?: 0
            val isLoggedIn = cbLogin.isChecked

            editor.putString("name", name)
            editor.putInt("age", age)
            editor.putBoolean("isLoggedIn", isLoggedIn)
            editor.apply()

            Toast.makeText(this, "Data Saved", Toast.LENGTH_SHORT).show()
        }

        // LOAD DATA
        btnLoad.setOnClickListener {
            val name = sharedPref.getString("name", "No Name")
            val age = sharedPref.getInt("age", 0)
            val isLoggedIn = sharedPref.getBoolean("isLoggedIn", false)

            etName.setText(name)
            etAge.setText(age.toString())
            cbLogin.isChecked = isLoggedIn

            Toast.makeText(this, "Data Loaded", Toast.LENGTH_SHORT).show()
        }

        // UPDATE DATA (same as save)
        btnUpdate.setOnClickListener {
            val name = etName.text.toString()
            val age = etAge.text.toString().toIntOrNull() ?: 0
            val isLoggedIn = cbLogin.isChecked

            editor.putString("name", name)
            editor.putInt("age", age)
            editor.putBoolean("isLoggedIn", isLoggedIn)
            editor.apply()

            Toast.makeText(this, "Data Updated", Toast.LENGTH_SHORT).show()
        }

        // DELETE NAME ONLY
        btnDelete.setOnClickListener {
            editor.remove("name")
            editor.apply()

            Toast.makeText(this, "Name Deleted", Toast.LENGTH_SHORT).show()
        }

        // CLEAR ALL DATA
        btnClear.setOnClickListener {
            editor.clear()
            editor.apply()

            Toast.makeText(this, "All Data Cleared", Toast.LENGTH_SHORT).show()
        }
    }
}