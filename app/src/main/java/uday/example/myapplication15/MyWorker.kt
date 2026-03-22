package uday.example.myapplication15

import android.content.Context
import androidx.work.*
import kotlinx.coroutines.delay

class MyWorker(context: Context, params: WorkerParameters)
    : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {

            for (i in 1..5) {
                delay(1000)
                setProgress(workDataOf("progress" to i * 20))
            }

            val response = RetrofitClient.api.getData()

            if (response.isSuccessful) {
                Result.success()
            } else {
                Result.retry()
            }

        } catch (e: Exception) {
            Result.failure()
        }
    }
}
