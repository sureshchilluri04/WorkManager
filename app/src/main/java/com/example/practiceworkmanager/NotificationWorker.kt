package com.example.practiceworkmanager
import android.Manifest
import android.content.Context
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.Worker
import androidx.work.WorkerParameters

class NotificationWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override fun doWork(): Result {
//        val notification = NotificationCompat.Builder(applicationContext, "default")
//            .setSmallIcon(
//                R.drawable.ic_launcher_background)
//            .setContentTitle("Task completed")
//            .setContentText("The background task has completed successfully.")
//            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
//            .build()
//
//        // Perform the background task here,
//        // such as displaying a notification
//        NotificationManagerCompat.from(applicationContext).notify(1, notification)
        Log.i("AppLogs", "First Work Manager do work")
        return Result.success()
    }
}