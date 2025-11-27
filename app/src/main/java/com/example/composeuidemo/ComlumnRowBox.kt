package com.example.composeuidemo

import android.adservices.adid.AdId
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composeuidemo.ui.theme.ComposeUIDemoTheme

class ComlumnRowBox : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            ComposeUIDemoTheme {
                    ListViewItem(
                        imgId = R.drawable.connor_sheehan_connor_sheehan_forager_print_cmyk,
                        name = "penterr bhaaya",
                        Occupation = "painter"
                    )
}
        }
    }
}

@Composable
fun ListViewItem(imgId: Int , name: String , Occupation: String)
{
    Row(Modifier.padding(28.dp)) {
        Image(
            painter = painterResource(imgId),
            contentDescription = "",
            Modifier.size(40.dp)
        )
        Column {
            Text(name,
                fontWeight = FontWeight.Bold)
            Text(Occupation,
                fontWeight = FontWeight.Thin,
                fontSize = 12.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview4() {
    ComposeUIDemoTheme {
        ListViewItem(imgId = R.drawable.connor_sheehan_connor_sheehan_forager_print_cmyk,
            name = "penter bhaaya",
            Occupation = "painter")    }
}