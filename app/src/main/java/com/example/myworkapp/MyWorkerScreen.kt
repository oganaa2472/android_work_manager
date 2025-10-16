package com.example.myworkapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.work.WorkInfo
import androidx.work.WorkManager
import com.example.myworkapp.WorkUiState

@Composable
fun MyWorkerScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val workManager = WorkManager.getInstance(context)

    val workerViewModel: WorkerViewModel = viewModel {
        WorkerViewModel(workManager)
    }
    val workUiState: WorkUiState by workerViewModel.workerUiState.collectAsState()

    Scaffold { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    workerViewModel.startWork()
                }
            ) {
                Text("Start Worker")
            }
            Button(
                onClick = {
                    workerViewModel.cancelWork()
                }
            ) {
                Text("Cancel Worker")
            }

            when (workUiState.state) {
                WorkInfo.State.SUCCEEDED -> {
                    Text("Worker output data: ${workUiState.outputData}")
                }
                WorkInfo.State.FAILED -> {
                    Text("Worker error message: ${workUiState.errorMessage}")
                }
                WorkInfo.State.RUNNING -> {
                    Text("Worker is running")
                }
                WorkInfo.State.ENQUEUED -> {
                    Text("Worker is enqueued")
                }
                else -> {
                    Text("Worker state: ${workUiState.state}")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyWorkerScreenPreview() {
    MyWorkerScreen()
}
