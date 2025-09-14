package com.example.calculadorapromedios

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.example.calculadorapromedios.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // IDs corregidos según tu XML
        val num1EditText = findViewById<EditText>(R.id.etCalificacion1)
        val num2EditText = findViewById<EditText>(R.id.etCalificacion2)
        val num3EditText = findViewById<EditText>(R.id.etCalificacion3)
        val calculateButton = findViewById<Button>(R.id.btnCalcular)
        val resultTextView = findViewById<TextView>(R.id.tvResultado)

        viewModel.promedio.observe(this, Observer { promedio ->
            resultTextView.text = "El promedio es: ${String.format("%.2f", promedio)}"
        })

        viewModel.guardarMensaje.observe(this, Observer { message ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        })

        calculateButton.setOnClickListener {
            try {
                val n1 = num1EditText.text.toString().toDouble()
                val n2 = num2EditText.text.toString().toDouble()
                val n3 = num3EditText.text.toString().toDouble()

                viewModel.calcularPromedio(n1, n2, n3)
            } catch (e: Exception) {
                Toast.makeText(this, "Ingrese valores válidos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
