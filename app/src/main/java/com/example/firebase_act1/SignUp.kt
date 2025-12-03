package com.example.firebase_act1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*
import com.google.firebase.auth.FirebaseAuth //  for authentication
import com.google.firebase.firestore.FirebaseFirestore

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //UI components
        val edtNameRja : EditText = findViewById(R.id.edtNameR)
        val edtEmailRja : EditText = findViewById(R.id.edtEmailR)
        val edtPasswordRja : EditText = findViewById(R.id.edtPasswordR)
        val btnSignupja : Button = findViewById(R.id.btnSignUp)

        //start connections
        val con = FirebaseFirestore.getInstance()
        val auth = FirebaseAuth.getInstance()

        //btn
        btnSignupja.setOnClickListener {
            val nameja = edtNameRja.text.toString()
            val emailja = edtEmailRja.text.toString()
            val passwordja = edtPasswordRja.text.toString()

            auth.createUserWithEmailAndPassword(emailja, passwordja)
                .addOnSuccessListener {
                    val userid = auth.currentUser!!.uid //FROM GENERATED AUTH we get uid
                    val values = mapOf( //to format it w field and value.
                        "nameja" to nameja,
                        "emailja" to emailja,
                        "roleja" to ""
                    )                                        //dat match user id
                    con.collection("users_v1").document(userid).set(values)
                        .addOnSuccessListener {
                            Toast.makeText(this, "Sign Up Successful", Toast.LENGTH_LONG).show()
                            val intent = Intent(this, Login::class.java)
                            startActivity(intent)
                        }
                }

                .addOnFailureListener {
                    e ->
                    Toast.makeText(this, "Sign Up Failed:" + e.message, Toast.LENGTH_LONG).show()
                }
            }
        }

}