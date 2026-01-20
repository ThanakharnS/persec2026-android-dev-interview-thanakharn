package com.thanakharn.persec2026_android_dev_interview_thanakharn

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.thanakharn.persec2026_android_dev_interview_thanakharn.test01.Test01
import com.thanakharn.persec2026_android_dev_interview_thanakharn.test02.Test02
import com.thanakharn.persec2026_android_dev_interview_thanakharn.test03.Test03
import com.thanakharn.persec2026_android_dev_interview_thanakharn.test04.Test04
import com.thanakharn.persec2026_android_dev_interview_thanakharn.test05.Test05
import com.thanakharn.persec2026_android_dev_interview_thanakharn.ui.theme.Persec2026_android_dev_interview_thanakharnTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val navController = rememberNavController()

            NavHost(
                   navController = navController,
                startDestination = "home"
            ) {


                composable("home") {
                    HomeScreen(navController)
                }

                composable("test01") {
                    Test01(navController)
                }

                composable("test02") {
                    Test02(navController)
                }

                composable("test03") {
                    Test03(navController)
                }

                composable("test04") {
                    Test04(navController)
                }

                composable("test05") {
                    Test05(navController)
                }

            }
        }
    }
}






@Composable
fun HomeScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            onClick = { navController.navigate("test01") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("แบบทดสอบที่ 1")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("test02") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("แบบทดสอบที่ 2")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("test03") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("แบบทดสอบที่ 3")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("test04") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("แบบทดสอบที่ 4")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("test05") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("แบบทดสอบที่ 5")
        }


    }
}



@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Persec2026_android_dev_interview_thanakharnTheme {
        Greeting("Android")
    }
}