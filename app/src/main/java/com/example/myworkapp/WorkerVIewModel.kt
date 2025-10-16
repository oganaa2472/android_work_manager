package com.example.myworkapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import java.util.concurrent.TimeUnit

private const val UNIQUE_WORKNAME = "my_work"

class WorkerViewModel(
    private val workManager: WorkManager
): ViewModel() {

    private val _workerUiState = MutableStateFlow(WorkUiState())
    val workerUiState: StateFlow<WorkUiState> = _workerUiState.asStateFlow()

    init {
        viewModelScope.launch {
            workManager.getWorkInfosForUniqueWorkFlow(UNIQUE_WORKNAME)
                .collectLatest { workInfos ->
                    val workInfo = workInfos.firstOrNull()
                    _workerUiState.update {
                        it.copy(state = workInfo?.state,outputData = workInfo?.outputData?.getString("output_data"),
                            errorMessage = workInfo?.outputData?.getString("error"),
                        )
                    }
                }
        }
    }

    fun startWork() {
        val inputData = workDataOf(
            "program" to "MS",
            "duration" to 5000L
        )
        val request = OneTimeWorkRequestBuilder<MyCoroutineWorker>()
            .setInputData(inputData)
            .setBackoffCriteria(
                backoffPolicy = BackoffPolicy.EXPONENTIAL,
                backoffDelay = 1000,
                timeUnit = TimeUnit.MILLISECONDS
            )
            .build()

        workManager.enqueueUniqueWork(
            UNIQUE_WORKNAME,
            ExistingWorkPolicy.REPLACE,
            request
        )
    }

    fun cancelWork() {
        workManager.cancelUniqueWork(UNIQUE_WORKNAME)
    }
}
