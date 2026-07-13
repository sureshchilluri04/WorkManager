package com.example.practiceworkmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.practiceworkmanager.ui.theme.PracticeWorkManagerTheme

import android.app.NotificationChannel
import android.app.NotificationManager
import android.net.NetworkRequest
import android.util.Log
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequest
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkRequest
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            PracticeWorkManagerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val firstRequest = OneTimeWorkRequestBuilder<NotificationWorker>()
                        .setInitialDelay(1, TimeUnit.SECONDS)
                        .build()

                    val secondRequest = OneTimeWorkRequest.Builder(SecondWorker::class.java)
                        .setInitialDelay(1, TimeUnit.SECONDS)
                        .build()

                    val thirdRequest = OneTimeWorkRequest.Builder(ThirdWorker::class.java)
                        .setInitialDelay(1, TimeUnit.SECONDS)
                        .build()


                    //Enqueue
                    WorkManager.getInstance(this)
                        .enqueue(firstRequest)

//                    //Enqueue
//                    WorkManager.getInstance(this)
//                        .beginUniqueWork("",  ExistingWorkPolicy.REPLACE, firstRequest)
//                        .then(secondRequest) // runs after firstWork completes
//                        .then(thirdRequest) // runs after firstWork completes
//                        .enqueue()

//                    //Enqueue
//                    WorkManager.getInstance(this)
//                        .beginUniqueWork("",  ExistingWorkPolicy.REPLACE, listOf(firstRequest,secondRequest))
//                        //.then(secondRequest) // runs after firstWork completes
//                        .then(thirdRequest) // runs after firstWork completes
//                        .enqueue()


//                    val syncWork = PeriodicWorkRequest.Builder(SecondWorker::class.java,15, TimeUnit.MINUTES)
//                        .setConstraints(
//                            Constraints.Builder()
//                               // .setRequiredNetworkType(NetworkType.UNMETERED)
//                                .build()
//                        )
//                        .build()
//                    WorkManager.getInstance(this).enqueueUniquePeriodicWork(
//                        "sync_data",
//                        ExistingPeriodicWorkPolicy.KEEP,
//                        syncWork
//                    )
                }
            }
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
    PracticeWorkManagerTheme {
        Greeting("Android")
    }
}