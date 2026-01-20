package com.thanakharn.persec2026_android_dev_interview_thanakharn.popUp

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun Alert_message_test01(
    title: String,
    message: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = {
            Button(onClick = onConfirm) {
                Text("ตกลง")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("ยกเลิก")
            }
        }
    )
}
