package ca.gbc.com3074.assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var hoursWorkedInput: TextInputEditText
    private lateinit var hourlyRateInput: TextInputEditText
    private lateinit var taxRateInput: TextInputEditText
    private lateinit var calculateButton: Button
    private lateinit var aboutButton: Button
    private lateinit var payResult: TextView
    private lateinit var overtimePayResult: TextView
    private lateinit var totalPayResult: TextView
    private lateinit var taxResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        hoursWorkedInput = findViewById(R.id.hoursWorkedInput)
        hourlyRateInput = findViewById(R.id.hourlyRateInput)
        taxRateInput = findViewById(R.id.taxRateInput)
        calculateButton = findViewById(R.id.calculateButton)
        aboutButton = findViewById(R.id.aboutButton)
        payResult = findViewById(R.id.payResult)
        overtimePayResult = findViewById(R.id.overtimePayResult)
        totalPayResult = findViewById(R.id.totalPayResult)
        taxResult = findViewById(R.id.taxResult)

        calculateButton.setOnClickListener {
            calculatePay()
        }


        aboutButton.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }
    }

    private fun calculatePay() {
        // Get input values
        val hoursWorkedStr = hoursWorkedInput.text.toString()
        val hourlyRateStr = hourlyRateInput.text.toString()
        val taxRateStr = taxRateInput.text.toString()


        if (hoursWorkedStr.isEmpty() || hourlyRateStr.isEmpty() || taxRateStr.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val hoursWorked = hoursWorkedStr.toDouble()
            val hourlyRate = hourlyRateStr.toDouble()
            val taxRate = taxRateStr.toDouble()


            if (hoursWorked < 0 || hourlyRate < 0 || taxRate < 0) {
                Toast.makeText(this, "Values must be positive", Toast.LENGTH_SHORT).show()
                return
            }


            val pay: Double
            val overtimePay: Double

            if (hoursWorked <= 40) {
                pay = hoursWorked * hourlyRate
                overtimePay = 0.0
            } else {
                pay = 40 * hourlyRate
                overtimePay = (hoursWorked - 40) * hourlyRate * 1.5
            }

            val totalPay = pay + overtimePay
            val tax = totalPay * taxRate


            payResult.text = String.format("Pay: $%.2f", pay)
            overtimePayResult.text = String.format("Overtime Pay: $%.2f", overtimePay)
            totalPayResult.text = String.format("Total Pay: $%.2f", totalPay)
            taxResult.text = String.format("Tax: $%.2f", tax)

        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show()
        }
    }
}