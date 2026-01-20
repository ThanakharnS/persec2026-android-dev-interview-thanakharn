package com.thanakharn.persec2026_android_dev_interview_thanakharn.test05

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun Test05(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "กรอกข้อมูลตัวเลข",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Input Positive Int") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(

            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val number = input.toIntOrNull()
                result = if (number != null && number > 0) {
                    sortDigitsDesc(number).toString()
                } else {
                    "Invalid Input"
                }
            }
        ) {
            Text("Sort")
        }

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("กลับหน้า Home")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Result: $result",
            style = MaterialTheme.typography.headlineSmall
        )
    }
}



fun sortDigitsDesc(num: Int): Int {
    return num
        .toString()
        .toCharArray()
        .sortedDescending()
        .joinToString("")
        .toInt()
}
