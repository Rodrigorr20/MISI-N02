package com.example.reservascupos

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
class ReservasActivity : AppCompatActivity() {

    private val viewModel: ReservasViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reservas)

        val tvCupos = findViewById<TextView>(R.id.tvCupos)
        val btnReservar = findViewById<Button>(R.id.btReservar)

        viewModel.cupos.observe(this) { cupos ->
            if (cupos > 0) {
                tvCupos.text = "Cupos: $cupos"
                btnReservar.isEnabled = true
            } else {
                tvCupos.text = "Agotado"
                btnReservar.isEnabled = false
            }
        }

        btnReservar.setOnClickListener {
            viewModel.reservar()
        }
    }
}