package com.example.calculadoraimc

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val imc = intent.getDoubleExtra("IMC", 0.0)
        val tvImc = findViewById<TextView>(R.id.tv_imc)
        tvImc.text = "%.2f".format(imc)
        val tvClassificacao = findViewById<TextView>(R.id.tv_classificacao)
        if(imc < 18.5){
            tvClassificacao.text = "ABAIXO DO PESO"
        } else if (imc < 25){
            tvClassificacao.text = "PESO NORMAL"
        }else if (imc < 30){
            tvClassificacao.text = "SOBREPESO"
        }else if (imc < 35){
            tvClassificacao.text = "OBESIDADE GRAU 1"
        }else if (imc < 40){
            tvClassificacao.text = "OBESIDADE GRAU 2"
        }else{
            tvClassificacao.text = "OBESIDADE GRAU 3"
        }

    }
}