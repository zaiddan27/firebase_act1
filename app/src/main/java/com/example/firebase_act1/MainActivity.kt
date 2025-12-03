package com.example.firebase_act1

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FieldValue // to get current date and time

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


        val edtpost: EditText = findViewById(R.id.edtPostja)
        val btnpost: Button = findViewById(R.id.btn_postja)

        //start connection
        val con = FirebaseFirestore.getInstance()

        btnpost.setOnClickListener {
            val userpost = edtpost.text.toString()

            //"content" : post
            val values = mapOf(
                "useridja" to "dbzdnd",
                "contentja" to userpost,
                "noOfLikesja" to 0,
                "noOfCommentsja" to 0,
                "createdatja" to FieldValue.serverTimestamp()

            )

            con.collection("posts_v2").add(values).addOnSuccessListener {
                Toast.makeText(this, "Post Successful", Toast.LENGTH_SHORT).show()
                // n need to import since its in widget import already.
            }
        }

    }
}