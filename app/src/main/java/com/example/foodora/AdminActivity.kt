package com.example.foodora

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class AdminActivity : AppCompatActivity() {

    lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        val textOrders = findViewById<TextView>(R.id.textOrders)

        database = FirebaseDatabase.getInstance().getReference("orders")

        database.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                var data = ""

                for(order in snapshot.children){

                    val item = order.child("item").value.toString()
                    val status = order.child("status").value.toString()

                    data += "Item: $item\n"
                    data += "Status: $status\n\n"
                }

                textOrders.text = data
            }

            override fun onCancelled(error: DatabaseError) {

            }
        })
    }
}