package com.example.foodora

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    lateinit var database: FirebaseDatabase

    var burgerCount = 0
    var pizzaCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        database = FirebaseDatabase.getInstance()

        val burgerQty = findViewById<TextView>(R.id.burgerQty)
        val pizzaQty = findViewById<TextView>(R.id.pizzaQty)

        val burgerPlus = findViewById<Button>(R.id.burgerPlus)
        val burgerMinus = findViewById<Button>(R.id.burgerMinus)

        val pizzaPlus = findViewById<Button>(R.id.pizzaPlus)
        val pizzaMinus = findViewById<Button>(R.id.pizzaMinus)

        val orderBtn = findViewById<Button>(R.id.orderBtn)

        val tokenText = findViewById<TextView>(R.id.tokenText)

        // BURGER +

        burgerPlus.setOnClickListener {

            burgerCount++
            burgerQty.text = burgerCount.toString()

        }

        // BURGER -

        burgerMinus.setOnClickListener {

            if (burgerCount > 0) {

                burgerCount--
                burgerQty.text = burgerCount.toString()

            }
        }

        // PIZZA +

        pizzaPlus.setOnClickListener {

            pizzaCount++
            pizzaQty.text = pizzaCount.toString()

        }

        // PIZZA -

        pizzaMinus.setOnClickListener {

            if (pizzaCount > 0) {

                pizzaCount--
                pizzaQty.text = pizzaCount.toString()

            }
        }

        // PLACE ORDER

        orderBtn.setOnClickListener {

            if (burgerCount == 0 && pizzaCount == 0) {

                Toast.makeText(
                    this,
                    "Select Items",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val total =
                    (burgerCount * 50) + (pizzaCount * 80)

                val items =
                    "Burger x$burgerCount, Pizza x$pizzaCount"

                val tokenNumber =
                    Random.nextInt(100, 999)

                val ref =
                    database.getReference("orders")

                val orderId =
                    ref.push().key!!

                val order = mapOf(
                    "items" to items,
                    "totalPrice" to total.toString(),
                    "token" to tokenNumber.toString(),
                    "status" to "Preparing"
                )

                ref.child(orderId).setValue(order)

                tokenText.text =
                    "Your Token Number: $tokenNumber"

                Toast.makeText(
                    this,
                    "Order Placed Successfully",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}