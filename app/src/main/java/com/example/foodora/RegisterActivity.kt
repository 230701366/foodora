package com.example.foodora

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : AppCompatActivity() {

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        auth = FirebaseAuth.getInstance()

        val email = findViewById<EditText>(R.id.registerEmail)
        val password = findViewById<EditText>(R.id.registerPassword)
        val btn = findViewById<Button>(R.id.createAccountBtn)

        btn.setOnClickListener {

            auth.createUserWithEmailAndPassword(
                email.text.toString(),
                password.text.toString()
            ).addOnCompleteListener {

                if(it.isSuccessful){

                    Toast.makeText(this,
                        "Account Created",
                        Toast.LENGTH_SHORT).show()

                    startActivity(Intent(this, LoginActivity::class.java))

                } else {

                    Toast.makeText(this,
                        "Registration Failed",
                        Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}