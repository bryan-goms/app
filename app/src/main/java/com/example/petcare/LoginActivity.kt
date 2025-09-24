package com.example.petcare


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.petcare.doAfterTextChanged

class LoginActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etEdad: EditText
    private lateinit var btnContinuar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etNombre = findViewById(R.id.etNombre)
        etEdad = findViewById(R.id.etEdad)
        btnContinuar = findViewById(R.id.btnContinuar)

        etNombre.doAfterTextChanged { etNombre.error = null }
        etEdad.doAfterTextChanged { etEdad.error = null }

        btnContinuar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val edadText = etEdad.text.toString().trim()
            val edad = edadText.toIntOrNull()

            var hayError = false

            if (nombre.length < 2) {
                etNombre.error = "Ingresa el nombre de la mascota (mín. 2 letras)"
                hayError = true
            }

            if (edad == null) {
                etEdad.error = "Ingresa una edad válida (solo números)"
                hayError = true
            } else if (edad < 0 || edad > 50) {
                etEdad.error = "Edad fuera de rango (0 a 50)"
                hayError = true
            }

            if (hayError) return@setOnClickListener

            val i = Intent(this, MainActivity::class.java).apply {
                putExtra("PET_NAME", nombre)
                putExtra("PET_AGE", edad)
            }
            startActivity(i)
            finish()
        }
    }
}
