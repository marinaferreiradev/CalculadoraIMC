package com.example.calculadoraimc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editPeso = findViewById<TextInputEditText>(R.id.edit_peso)
        val editAltura = findViewById<TextInputEditText>(R.id.edit_altura)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        btnCalcular.setOnClickListener {
            val peso = editPeso.text.toString().toDoubleOrNull()
            val altura = editAltura.text.toString().toDoubleOrNull()

            if (peso == null || altura == null){
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            } else if (peso <= 0 || altura <= 0){
                Toast.makeText(this, "Valor inválido", Toast.LENGTH_SHORT).show()
            }else {
                val imc = peso / (altura * altura)
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("IMC", imc)
                startActivity(intent)
            }

        }
    }
}