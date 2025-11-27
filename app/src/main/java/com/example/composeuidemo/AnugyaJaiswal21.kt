package com.example.composeuidemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composeuidemo.ui.theme.ComposeUIDemoTheme

class AnugyaJaiswal21 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ComposeUIDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    WorkshopApp()
                }
            }
        }
    }
}

@Composable
fun WorkshopApp() {

    var name = remember { mutableStateOf("") }
    var regNo = remember { mutableStateOf("") }
    var level = remember { mutableStateOf("") }
    var date = remember { mutableStateOf("") }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Text("Registration Form")

        Image(
            painter = painterResource(id = R.drawable.anugya_passport_size),
            contentDescription = "Profile image"
        )
        TextField(
            value = name.value,
            onValueChange = { name.value = it },
            placeholder = { Text("Enter Your Name") }
        )
        TextField(
            value = regNo.value,
            onValueChange = { regNo.value = it },
            placeholder = { Text("Enter Your Registration Number") }
        )

        TextField(
            value = level.value,
            onValueChange = { level.value = it },
            placeholder = { Text("Beginner / Intermediate / Advanced") }
        )
        TextField(
            value = date.value,
            onValueChange = { date.value = it },
            placeholder = { Text("") }
        )
        Button(onClick = {}) {
            Text("Enroll Now")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewWorkshop() {
    WorkshopApp()
}
