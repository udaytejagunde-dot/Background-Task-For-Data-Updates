package uday.example.myapplication15

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.work.*
import com.example.myapplication15.R
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private lateinit var textView: TextView
    private lateinit var btnOneTime: Button
    private lateinit var btnPeriodic: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        progressBar = findViewById(R.id.progressBar)
        textView = findViewById(R.id.textView)
        btnOneTime = findViewById(R.id.btnStart)
        btnPeriodic = findViewById(R.id.btnPeriodic)

        btnOneTime.setOnClickListener {
            startOneTimeWork()
        }

        btnPeriodic.setOnClickListener {
            startPeriodicWork()
        }
    }

    private fun startOneTimeWork() {

        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val request = OneTimeWorkRequestBuilder<MyWorker>()
            .setConstraints(constraints)
            .build()

        val workManager = WorkManager.getInstance(this)
        workManager.enqueue(request)

        workManager.getWorkInfoByIdLiveData(request.id)
            .observe(this, Observer { workInfo ->

                val progress = workInfo.progress.getInt("progress", 0)
                progressBar.progress = progress
                textView.text = "Progress: $progress%"

                if (workInfo.state == WorkInfo.State.SUCCEEDED) {
                    textView.text = "Task Completed ✅"
                }
            })
    }

    private fun startPeriodicWork() {

        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val periodicRequest = PeriodicWorkRequestBuilder<MyWorker>(
            15, TimeUnit.MINUTES
        ).setConstraints(constraints).build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "MyPeriodicWork",
            ExistingPeriodicWorkPolicy.KEEP,
            periodicRequest
        )

        Toast.makeText(this, "Periodic Work Started", Toast.LENGTH_SHORT).show()
    }
}