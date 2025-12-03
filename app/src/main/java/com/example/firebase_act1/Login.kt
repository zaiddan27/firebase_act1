package com.example.firebase_act1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*
import com.google.firebase.auth.FirebaseAuth //  for authentication

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //UI COMPONENTS
        val edtNameja: EditText = findViewById(R.id.edtName)
        val edtPassja: EditText = findViewById(R.id.edtPass)
        val btnSigninja: Button = findViewById(R.id.btnSignin)

        //start connections
        val con = FirebaseAuth.getInstance()
        val auth = FirebaseAuth.getInstance()

        //BTN functions
        btnSigninja.setOnClickListener {
            //user input
            val emailja = edtNameja.text.toString()
            val passwordja = edtPassja.text.toString()

            auth.signInWithEmailAndPassword(emailja, passwordja)

                .addOnFailureListener { e ->
                    Toast.makeText(this, "Login Failed:" + e.message, Toast.LENGTH_LONG).show()
                }

                .addOnSuccessListener {
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_LONG).show()
                    //transfer to display
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                }
        }
    }
}