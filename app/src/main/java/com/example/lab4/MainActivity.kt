package com.example.lab4

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import com.example.lab4.databinding.ActivityMainBinding
import java.text.NumberFormat
import kotlin.math.ceil

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set initial tip text
        displayTip(0.0)

        // Add text watchers to recalculate tip on input change
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calculateTip()
            }
        }

        binding.costOfService.addTextChangedListener(textWatcher)
        binding.tipPercentage.addTextChangedListener(textWatcher)

        binding.roundUpSwitch.setOnCheckedChangeListener { _, _ ->
            calculateTip()
        }
    }

    private fun calculateTip() {
        // Get the bill amount
        val costString = binding.costOfService.text.toString()
        val cost = costString.toDoubleOrNull()
        if (cost == null || cost == 0.0) {
            displayTip(0.0)
            return
        }

        // Get the tip percentage (default 15% if empty)
        val tipPercentString = binding.tipPercentage.text.toString()
        val tipPercent = if (tipPercentString.isEmpty()) {
            15.0
        } else {
            tipPercentString.toDoubleOrNull() ?: return displayTip(0.0)
        }

        // Calculate tip
        var tip = cost * tipPercent / 100.0

        // Round up if needed
        if (binding.roundUpSwitch.isChecked) {
            tip = ceil(tip)
        }

        displayTip(tip)
    }

    private fun displayTip(tip: Double) {
        val formattedTip = NumberFormat.getCurrencyInstance().format(tip)
        binding.tipResult.text = getString(R.string.tip_amount, formattedTip)
    }
}
