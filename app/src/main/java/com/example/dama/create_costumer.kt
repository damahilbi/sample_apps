package com.example.dama

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class create_costumer : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_costumer)

        val etNamaCustomer = findViewById<EditText>(R.id.editTextName)
        val btnSimpan = findViewById<Button>(R.id.buttonSave)

        btnSimpan.setOnClickListener {
            val nama = etNamaCustomer.text.toString()

            if (nama.isEmpty()) {
                Toast.makeText(this, "Nama customer tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Customer '$nama' berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                finish() // kembali ke list_costumer
            }
        }
    }
}
