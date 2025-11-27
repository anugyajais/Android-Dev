package com.example.composeuidemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.composeuidemo.ui.theme.ComposeUIDemoTheme

class TextInput : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            ComposeUIDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting2(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
//@Preview(showBackground = true, heightDp = 200 , widthDp = 20)
//@Composable
//fun PreviewFunc()
//{
//    BoxDemo()
//}

@Composable
fun ColumnDemo(){
    Column (

        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
            Text(text = "sadsx")
            Text(text = "lkkmt")
    }
}

@Composable
fun RowDemo(){
    Row (

        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ){
        Text(text = "A" , fontSize = 24.sp)
        Text(text = "B" , fontSize = 24.sp)
    }
}


@Composable
fun TextFieldInput()
{
    val state = remember{mutableStateOf(value = " ")}
    TextField(
        value = state.value,
        onValueChange = {
            state.value = it
        },
        label = {
            Text(text = "First Text Fieldd")
        }
    )
}
@Composable
fun Greeting2(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//    TextFieldInput()
    RowDemo()
//    ColumnDemo()
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview3() {
    ComposeUIDemoTheme {
        Greeting2("Android")
    }
}