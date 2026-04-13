package com.example.sideeffects

import android.util.Log
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import kotlinx.coroutines.delay


// If rotate in between then - StandaloneCoroutine was cancelled and the launched effect will be launched again.
// Whenever configuration change will happen compose will dispose the composable and re-run all the coroutine scopes to prevent memory leak.
@Composable
fun LaunchedEffectDEEP() {

    var counter by remember { mutableIntStateOf(0) }

    // It launch a Coroutine Scope everytime key is changed or LaunchedEffect is called.
    LaunchedEffect(key1 = Unit) {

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

    var text = "Counter is running $counter"
    if(counter == 10) text = "Counter is stopped!"

    Text(text = text)

}

// LaunchedEffect is a composable function.
@Composable
fun LaunchedEffects() {

    // Two Problems
    // 1. Indefinite times update.
    // 2. If call take time then ui freeze.
    var nums = remember { mutableStateOf(emptyList<Int>()) }

    // It will run only once no matter how many times composable recomposes.
    // key1 defines how many time the composable will be called.
    LaunchedEffect(key1 = Unit) {
        nums.value = getCategories()
    }

    LazyColumn {
        items(nums.value) {
            Text(text = nums.toString())
        }
    }
}

fun getCategories(): List<Int> = listOf(1, 2, 3, 4, 5, 6, 7, 8)
