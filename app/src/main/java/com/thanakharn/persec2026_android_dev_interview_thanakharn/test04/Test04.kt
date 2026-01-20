package com.thanakharn.persec2026_android_dev_interview_thanakharn.test04

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun Test04(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    var intInput by remember { mutableStateOf("") }
    var romanInput by remember { mutableStateOf("") }

    val romanResult = intInput.toIntOrNull()?.let {
        if (it > 0) intToRoman(it) else ""
    } ?: ""

    val intResult = if (romanInput.isNotBlank())
        romanToInt(romanInput).takeIf { it > 0 }?.toString() ?: ""
    else ""

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Spacer(modifier = Modifier.height(32.dp))

        Text("Modern Roman Numerals", style = MaterialTheme.typography.headlineSmall)

        // Int -> Roman
        OutlinedTextField(
            value = intInput,
            onValueChange = { intInput = it },
            label = { Text("Input Int") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Roman Result: $romanResult")

        Spacer(modifier = Modifier.height(16.dp))

        // Roman -> Int
        OutlinedTextField(
            value = romanInput,
            onValueChange = { romanInput = it },
            label = { Text("Input Roman Numerals") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Int Result: $intResult")


        Spacer(modifier = Modifier.height(64.dp))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("กลับหน้า Home")
        }
    }
}


fun intToRoman(num: Int): String {
    val values = listOf(
        1000 to "M",
        900 to "CM",
        500 to "D",
        400 to "CD",
        100 to "C",
        90 to "XC",
        50 to "L",
        40 to "XL",
        10 to "X",
        9 to "IX",
        5 to "V",
        4 to "IV",
        1 to "I"
    )

    var number = num
    val result = StringBuilder()

    for ((value, symbol) in values) {
        while (number >= value) {
            result.append(symbol)
            number -= value
        }
    }
    return result.toString()
}



fun romanToInt(s: String): Int {
    val map = mapOf(
        'I' to 1,
        'V' to 5,
        'X' to 10,
        'L' to 50,
        'C' to 100,
        'D' to 500,
        'M' to 1000
    )

    var total = 0
    var prev = 0

    for (c in s.uppercase().reversed()) {
        val value = map[c] ?: return -1
        if (value < prev) total -= value
        else {
            total += value
            prev = value
        }
    }
    return total
}
