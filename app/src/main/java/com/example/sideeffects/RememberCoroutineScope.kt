package com.example.sideeffects

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/* Problems of Launched Effects:
   1. It is a composable fun - It need to be called within composable.
   2. The coroutine inside the LE is totally managed by LE. - limited functions
   3. Run during initial composition or key change.
* */

// We have two ways to handle Side Effects
// 1. LaunchedEffect.
// 2. Remember Coroutine Scope.


// On configuration change - Job was cancelled and new scope will be launch again.
@Composable
fun RCS(){

    var counter by remember { mutableIntStateOf(0) }

    // This scope is associated with the lifecycle of this composable.
    var scope = rememberCoroutineScope()

    var text = "Counter is running $counter"
    if(counter == 10){
        text = "Counter is stopped!"
    }

    Column {
        Text(text = text)
        Button(onClick = {
            scope.launch {
                Log.d("Launched Effect", " Started...")
                try {
                    for (i in 1..10) {
                        counter++
                        // we are able to call delay bcz it is a coroutine scope.
                        delay(1000)
                    }
                }catch (e: Exception){
                    Log.d("Launched Effect",e.message.toString())
                }
            }
        }) {
            Text(text = "Click to count")
        }
    }

}