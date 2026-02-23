package com.example.tp01ale2026

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

        // Calculadora Básica
        val editNum1 = findViewById<EditText>(R.id.editNum1)
        val editNum2 = findViewById<EditText>(R.id.editNum2)
        val txtCalcResult = findViewById<TextView>(R.id.txtCalcResult)

        findViewById<Button>(R.id.btnSum).setOnClickListener { calculate("+", editNum1, editNum2, txtCalcResult) }
        findViewById<Button>(R.id.btnSub).setOnClickListener { calculate("-", editNum1, editNum2, txtCalcResult) }
        findViewById<Button>(R.id.btnMult).setOnClickListener { calculate("*", editNum1, editNum2, txtCalcResult) }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { calculate("/", editNum1, editNum2, txtCalcResult) }

        // Lei de Ohm
        val editResistance = findViewById<EditText>(R.id.editResistance)
        val editCurrent = findViewById<EditText>(R.id.editCurrent)
        val txtOhmResult = findViewById<TextView>(R.id.txtOhmResult)
        val btnCalculateV = findViewById<Button>(R.id.btnCalculateV)

        btnCalculateV.setOnClickListener {
            val rStr = editResistance.text.toString()
            val iStr = editCurrent.text.toString()

            if (rStr.isNotEmpty() && iStr.isNotEmpty()) {
                val r = rStr.toDouble()
                val i = iStr.toDouble()
                val v = r * i
                txtOhmResult.text = "Resultado: V = %.2f Volts".format(v)
            } else {
                Toast.makeText(this, "Preencha R e I", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun calculate(op: String, n1: EditText, n2: EditText, resultView: TextView) {
        val s1 = n1.text.toString()
        val s2 = n2.text.toString()

        if (s1.isNotEmpty() && s2.isNotEmpty()) {
            val num1 = s1.toDouble()
            val num2 = s2.toDouble()
            var res = 0.0

            when (op) {
                "+" -> res = num1 + num2
                "-" -> res = num1 - num2
                "*" -> res = num1 * num2
                "/" -> {
                    if (num2 != 0.0) {
                        res = num1 / num2
                    } else {
                        Toast.makeText(this, "Divisão por zero!", Toast.LENGTH_SHORT).show()
                        return
                    }
                }
            }
            resultView.text = "Resultado: %.2f".format(res)
        } else {
            Toast.makeText(this, "Preencha os dois números", Toast.LENGTH_SHORT).show()
        }
    }
}