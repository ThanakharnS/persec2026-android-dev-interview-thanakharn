package com.thanakharn.persec2026_android_dev_interview_thanakharn.test02

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun Test02(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    var input by remember { mutableStateOf("TH10, TH3Netflix, TH1, TH7") }
    var output by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Input Array", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(24.dp))

        Text("")

        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            modifier = Modifier
                .height(55.dp)
                .width(220.dp),
            onClick = {
                val list = input.split(",").map { it.trim() }
                val sorted = sortCodes(list)
                output = sorted.joinToString(", ")
            }
        ) {
            Text("เรียงลำดับใหม่")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("กลับหน้า Home")
        }
        Spacer(modifier = Modifier.height(24.dp))

        Text("Output", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = output,
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            readOnly = true
        )

    }
}






fun sortCodes(input: List<String>): List<String> {
    return input.sortedWith(compareBy(
        { extractPrefix(it) },
        { extractNumber(it) },
        { extractSuffix(it) }
    ))
}

fun extractPrefix(s: String) = s.takeWhile { !it.isDigit() }

fun extractNumber(s: String): Int {
    val num = s.dropWhile { !it.isDigit() }.takeWhile { it.isDigit() }
    return if (num.isEmpty()) 0 else num.toInt()
}

fun extractSuffix(s: String) =
    s.dropWhile { !it.isDigit() }.dropWhile { it.isDigit() }
