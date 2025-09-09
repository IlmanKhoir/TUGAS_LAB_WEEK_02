package com.example.tugas_lab_week_02

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.graphics.Color
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import kotlin.text.uppercase
import java.lang.IllegalArgumentException
import android.content.Intent
import kotlin.let
import android.widget.Button



class ResultActivity : AppCompatActivity() {
    companion object {
        private const val COLOR_KEY = "COLOR_KEY"
        private const val ERROR_KEY = "ERROR_KEY"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)
        if(intent != null){
            val colorCode = intent.getStringExtra(COLOR_KEY)
            val backgroundScreen =
                findViewById<ConstraintLayout>(R.id.background_screen)
            try {
                backgroundScreen.setBackgroundColor(Color.parseColor("#$colorCode"))
            }
            catch (ex: IllegalArgumentException){
                Intent().let {
                        errorIntent ->
                    errorIntent.putExtra(ERROR_KEY, true)
                    setResult(RESULT_OK, errorIntent)
                    finish()
                }
            }
            val resultMessage =
                findViewById<TextView>(R.id.color_code_result_message)
            resultMessage.text = getString(R.string.color_code_result_message,
                colorCode?.uppercase())

            val button : Button = findViewById(R.id.button)
            button.setOnClickListener{
                finish()
            }

        }
    }
}