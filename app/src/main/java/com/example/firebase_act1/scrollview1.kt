package com.example.firebase_act1

import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*
import android.text.format.DateFormat
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Source

class scrollview1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_scrollview1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val vlayout :LinearLayout = findViewById(R.id.Llayoutja)

        val con = FirebaseFirestore.getInstance()

        con.collection("posts_v2")
            .get(Source.SERVER)
            .addOnSuccessListener { records ->

                for(record in records){
                    val inflater = LayoutInflater.from(this)
                    val template = inflater.inflate(R.layout.activity_display, vlayout,false)

                    val txtContent : TextView = template.findViewById(R.id.txtContent)
                    val txtUserId : TextView = template.findViewById(R.id.txtUser)
                    val txtDate : TextView = template.findViewById(R.id.txtDate)
                    val txtLikes : TextView = template.findViewById(R.id.txtLike)
                    val txtComment : TextView = template.findViewById(R.id.txtComments)

                    val content = record.getString("contentja")
                    val userId = record.getString("useridja")
                    val likes = record.getLong("noOfLikesja")
                    val comment = record.getLong("noOfCommentsja")
                    val date = record.getTimestamp("createdatja")

                    if(date != null){
                        val dateTime = date.toDate()
                        val formatted_date = DateFormat.format("MMM dd,yyyy HH:mm", dateTime).toString()
                        txtDate.text = formatted_date
                    }

                    txtContent.text = content
                    txtUserId.text = userId
                    txtLikes.text = likes.toString()
                    txtComment.text = comment.toString()

                    vlayout.addView(template)
                }
            }
            .addOnFailureListener { exception ->
                Toast.makeText(this, "Error: ${exception.message}", Toast.LENGTH_LONG).show()
            }
    }
}