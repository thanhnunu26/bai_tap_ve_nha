package com.example.paymentapp

import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val radioGroup = findViewById<RadioGroup>(R.id.radioGroupPayment)
        val btnContinue = findViewById<Button>(R.id.btnContinue)

        val layoutPaypal = findViewById<LinearLayout>(R.id.layoutPaypal)
        val layoutGoogle = findViewById<LinearLayout>(R.id.layoutGoogle)
        val layoutApple = findViewById<LinearLayout>(R.id.layoutApple)

        btnContinue.isEnabled = false

        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            btnContinue.isEnabled = true

            layoutPaypal.setBackgroundResource(
                if (checkedId == R.id.radioPaypal)
                    R.drawable.bg_selected
                else
                    R.drawable.bg_unselected
            )

            layoutGoogle.setBackgroundResource(
                if (checkedId == R.id.radioGoogle)
                    R.drawable.bg_selected
                else
                    R.drawable.bg_unselected
            )

            layoutApple.setBackgroundResource(
                if (checkedId == R.id.radioApple)
                    R.drawable.bg_selected
                else
                    R.drawable.bg_unselected
            )
        }
    }
}
