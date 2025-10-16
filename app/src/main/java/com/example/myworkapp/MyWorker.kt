package com.example.myworkapp

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class MyWorker(
    context: Context,
    workerParams: WorkerParameters
): Worker(context,workerParams) {
    override fun doWork(): Result {
        //return Result.success()
        return runCatching {

            for(
                i in 1..20
            ) {
                Log.i("MyWorker"," iteration ${i}")
                Log.i("MyWorker"," ${Thread.currentThread().name} ")
                Thread.sleep(1000)
                if(isStopped){
                    Result.failure()
                }
            }

        }.fold(
            onSuccess = {
                Result.success()
            },
            onFailure = {
                Result.failure()
            }
        )
    }

}