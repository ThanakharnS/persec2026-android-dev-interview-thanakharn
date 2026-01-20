package com.thanakharn.persec2026_android_dev_interview_thanakharn.test01

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.thanakharn.persec2026_android_dev_interview_thanakharn.popUp.Alert_message_test01


@Composable
fun Test01(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    var text by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    val status = true
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "กรอกสัญลักษณ์",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("กรุณากรอกข้อมูลที่ต้องการตรวจสอบ") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            modifier = Modifier
                .height(55.dp)
                .width(220.dp),
            onClick = {

                val isValid = isValid(text)
                result = if (isValid) "✅ ถูกต้อง (true)" else "❌ ไม่ถูกต้อง (false)"
                Toast.makeText(context, "กรอก: $text", Toast.LENGTH_SHORT).show()

            }
        ) {
            Text("ตรวจสอบ")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                navController.popBackStack()   // 👈 กลับไปหน้า Home
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("กลับหน้า Home")
        }

        Spacer(modifier = Modifier.height(32.dp))

        result?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}


fun isValid(input: String): Boolean {
    val stack = ArrayDeque<Char>()

    for (c in input) {
        when (c) {
            '(', '[', '{' -> stack.addLast(c)

            ')' -> {
                if (stack.isEmpty() || stack.removeLast() != '(') return false
            }

            ']' -> {
                if (stack.isEmpty() || stack.removeLast() != '[') return false
            }

            '}' -> {
                if (stack.isEmpty() || stack.removeLast() != '{') return false
            }

            else -> return false // ถ้ามีอักขระอื่น ให้ false
        }
    }

    return stack.isEmpty()
}




