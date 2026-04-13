package com.example.sideeffects

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.sideeffects.ui.theme.SideEffectsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SideEffectsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Count(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Count(modifier: Modifier) {

    val count = remember { mutableIntStateOf(0) }
    var key = count.intValue % 3 == 0

    LaunchedEffect(key1 = key) {
        Log.d("Side Effects", "Current count is ${count.intValue}")
    }

    Button(onClick = { count.intValue++ }) {
        Text(text = "Click to count")
    }

}
