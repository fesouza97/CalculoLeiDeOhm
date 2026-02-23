package com.example.calculoleideohm

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var edtV: EditText
    private lateinit var edtI: EditText
    private lateinit var edtR: EditText
    private lateinit var txtFormula: TextView
    private lateinit var txtResultado: TextView
    private lateinit var txtCalculo: TextView
    private lateinit var radioGroup: RadioGroup

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtV = findViewById(R.id.edtV)
        edtI = findViewById(R.id.edtI)
        edtR = findViewById(R.id.edtR)
        txtFormula = findViewById(R.id.txtFormula)
        txtResultado = findViewById(R.id.txtResultado)
        txtCalculo = findViewById(R.id.txtCalculo)
        radioGroup = findViewById(R.id.rgEscolha)

        atualizarCampos()

        radioGroup.setOnCheckedChangeListener { _, _ ->
            atualizarCampos()
        }

        findViewById<Button>(R.id.btnCalcular).setOnClickListener {
            calcular()
        }
    }

    private fun atualizarCampos() {
        edtV.isEnabled = true
        edtI.isEnabled = true
        edtR.isEnabled = true

        edtV.text.clear()
        edtI.text.clear()
        edtR.text.clear()
        txtResultado.text = "Resultado:"
        txtCalculo.text = ""

        when (radioGroup.checkedRadioButtonId) {
            R.id.rbV -> {
                txtFormula.text = "Fórmula: V = R × I"
                edtV.isEnabled = false
            }
            R.id.rbI -> {
                txtFormula.text = "Fórmula: I = V ÷ R"
                edtI.isEnabled = false
            }
            R.id.rbR -> {
                txtFormula.text = "Fórmula: R = V ÷ I"
                edtR.isEnabled = false
            }
        }
    }

    private fun calcular() {
        try {
            when (radioGroup.checkedRadioButtonId) {

                R.id.rbV -> {
                    val r = edtR.text.toString().toDouble()
                    val i = edtI.text.toString().toDouble()
                    val v = r * i

                    txtResultado.text = "Resultado: V = $v V"
                    txtCalculo.text = "V = R × I\nV = $r × $i\nV = $v"
                }

                R.id.rbI -> {
                    val v = edtV.text.toString().toDouble()
                    val r = edtR.text.toString().toDouble()
                    val i = v / r

                    txtResultado.text = "Resultado: I = $i A"
                    txtCalculo.text = "I = V ÷ R\nI = $v ÷ $r\nI = $i"
                }

                R.id.rbR -> {
                    val v = edtV.text.toString().toDouble()
                    val i = edtI.text.toString().toDouble()
                    val r = v / i

                    txtResultado.text = "Resultado: R = $r Ω"
                    txtCalculo.text = "R = V ÷ I\nR = $v ÷ $i\nR = $r"
                }
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Preencha corretamente os campos", Toast.LENGTH_SHORT).show()
        }
    }
}