package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)  // ← Este layout ahora existe

        etUsername = findViewById(R.id.et_username)    // ← Estos IDs ahora existen
        etPassword = findViewById(R.id.et_password)    // ← Estos IDs ahora existen
        btnLogin = findViewById(R.id.btn_login)        // ← Estos IDs ahora existen

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (username == "usuario1" && password == "usuario123") {
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish() // Cierra la pantalla de login
            } else {
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}