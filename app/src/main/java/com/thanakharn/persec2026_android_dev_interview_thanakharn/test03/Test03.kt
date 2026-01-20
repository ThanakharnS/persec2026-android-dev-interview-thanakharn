package com.thanakharn.persec2026_android_dev_interview_thanakharn.test03

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun Test03(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    var searchText by remember { mutableStateOf("") }

    // items ตามโจทย์ตัวอย่าง (ห้ามเปลี่ยน)
    val items = arrayOf(
        "Mother",
        "Think",
        "Worthy",
        "Apple",
        "Android"
    )

    val results = remember(searchText) {
        autocomplete(searchText, items, maxResult = 2)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Test 03 : Autocomplete")

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            label = { Text("Search") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(results) { item ->
                Text(item, modifier = Modifier.padding(8.dp))
            }
        }

        Spacer(modifier = Modifier.height(64.dp))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("กลับหน้า Home")
        }
    }
}


fun autocomplete(
    search: String,
    items: Array<String>,
    maxResult: Int
): List<String> {

    if (search.isBlank()) return emptyList()

    val keyword = search.lowercase()

    // คำที่มี keyword อยู่
    val matched = items.filter {
        it.lowercase().contains(keyword)
    }

    // หัว
    val start = matched.filter {
        it.lowercase().startsWith(keyword)
    }

    // กลาง
    val middle = matched.filter {
        val lower = it.lowercase()
        val index = lower.indexOf(keyword)
        index > 0 && index + keyword.length < lower.length
    }

    // ท้าย
    val end = matched.filter {
        it.lowercase().endsWith(keyword)
    }

    return (start + middle + end)
        .distinct()
        .take(maxResult)
}








