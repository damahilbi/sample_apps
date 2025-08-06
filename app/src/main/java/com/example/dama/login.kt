package com.example.dama

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class login : AppCompatActivity() {

    private lateinit var dbHelper: UserDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        dbHelper = UserDatabaseHelper(this)

        val username = findViewById<EditText>(R.id.username).toString()
        val passwoard= findViewById<EditText>(R.id.password).toString()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val isValid = dbHelper.checkUser(username, passwoard)
        if (isValid) {
            Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, list_costumer::class.java)

            intent.putExtra("username", username)
            startActivity(intent)

            finish()
        }else{
            Toast.makeText(this, "Login Gagal: User Tidak diTemukan", Toast.LENGTH_SHORT).show()
        }
    }
}