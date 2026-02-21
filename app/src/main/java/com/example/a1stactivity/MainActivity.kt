package com.example.a1stactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a1stactivity.ui.theme._1stActivityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            _1stActivityTheme {
                // A surface container using the 'background' color from the theme
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    Greeting("Android")
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {

    var counter by remember {
        mutableStateOf("0")
    }

    Column (verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "Test")

        Text(text = counter, fontSize = 40.sp,fontWeight = FontWeight.Bold)
        // ITS PLUS OR MINUS
        Row {
            Button(onClick = {
                             var add = counter.toInt()
                             add ++
                             counter = add.toString();
                             }, shape = RoundedCornerShape(8.dp)) {
                Text(text = "+")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = {
                            var sub = counter.toInt()
                            sub --;
                            counter = sub.toString()
                            }, shape = RoundedCornerShape(8.dp)) {
                Text(text = "-")
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    _1stActivityTheme {
        Greeting("Android")
    }
}