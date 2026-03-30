package com.example.socialinteractionsapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.viewmodel.CreationExtras

class MainActivity : AppCompatActivity()



{
    //Declaring variables for UI elements
    lateinit var timeInput: EditText
    lateinit var btnSuggest: Button
    lateinit var txtSuggestion: TextView
    lateinit var btnClear: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Initializing UI elements by finding them using their IDs
        timeInput = findViewById(R.id.timeInput)
        btnSuggest = findViewById(R.id.btnSuggest)
        txtSuggestion = findViewById(R.id.txtSuggestion)
        btnClear = findViewById(R.id.btnClear)

        // Set an OnClickListener for the Suggest button
        btnSuggest.setOnClickListener {
            val time = timeInput.text.toString().trim().lowercase()

            // Check if the input is empty
            if (time.isEmpty()) {
                // If empty, show an error message on the timeInput EditText
                timeInput.error = "Please fill in required information"
            } else {
                if (time == "Morning") {
                    txtSuggestion.text = "Send a Good morning text to a family member"
                } else if (time == "mid-morning") {
                    txtSuggestion.text = "Reach out to a colleague with a quick Thank you"
                } else if (time == "Afternoon") {
                    txtSuggestion.text = "Send funny meme or interesting link with a friend"
                } else if (time == "Afternoon snack time") {
                    txtSuggestion.text = "Send a quick thinking of you message"
                } else if (time == "Dinner") {
                    txtSuggestion.text = "Call a friend or relative for a 5-min Catch up"
                } else if (time == "After Dinner/Night") {
                    txtSuggestion.text = "Leave a thoughtful comment on a friend's post"
                } else {
                    txtSuggestion.text = "Please enter a valid time of day"
                }
            }
        }

        // Set an OnClickListener for the Clear button
        btnClear.setOnClickListener {
            timeInput.text.clear()
            txtSuggestion.text = ""




        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}