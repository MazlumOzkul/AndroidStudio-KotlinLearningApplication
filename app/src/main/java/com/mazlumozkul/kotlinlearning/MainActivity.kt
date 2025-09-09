package com.mazlumozkul.kotlinlearning

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var myTextView : TextView
    private lateinit var myButton : Button
    private lateinit var numberone : EditText
    private lateinit var number2Text : EditText





    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        myTextView = findViewById(R.id.textView)
        myButton = findViewById(R.id.button)
        numberone= findViewById(R.id.numberone)
        number2Text = findViewById(R.id.number2Text)



    }

     fun buttonClicked(view : View){

         val numberone = numberone.text.toString()
         val number2Text = number2Text.text.to




     }


}


