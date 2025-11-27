package com.example.composeuidemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.example.composeuidemo.ui.theme.ComposeUIDemoTheme

class TextModifier : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeUIDemoTheme {
                Scaffold(modifier = Modifier) { innerPadding ->
                    GreetingPreview2(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun GreetingPreview2() {

//    Text(
//        text = "Hello Composable !",
//        fontStyle = FontStyle.Italic,
//        fontWeight = FontWeight.ExtraBold,
//        color = Color.Red,
//        textAlign = TextAlign.Center,
//        fontFamily = FontFamily.Cursive
//    )
   /* Image(
        painter = painterResource(id = R.drawable.heart),
        contentDescription =  "Image",
        contentScale = ContentScale.Crop,
        colorFilter = ColorFilter.tint(Color.Blue)
    )*/
    Button({}, enabled = true) {
        Text("Fist Button")
        Image(painter = painterResource(R.drawable.heart) , contentDescription = " ",colorFilter = ColorFilter.tint(Color.Red))

        Image(painter = painterResource(R.drawable.wilted_flower__streamline_emojitwo)," ")
    }
    /*TextField(
        "Hello", {},
        label ={
            Text("First ")
        }
    )*/
}