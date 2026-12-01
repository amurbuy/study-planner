package com.example.studyplanner.reminder

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.studyplanner.data.TaskRepository

class ReminderWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        return try {
            // The app may be closed, so MainActivity has not initialized the repository yet
            TaskRepository.init(applicationContext)

            val unfinished = TaskRepository.countUnfinishedTasks()
            ReminderNotification.show(applicationContext, unfinished)

            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }
}