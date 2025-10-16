package com.example.myworkapp

import androidx.annotation.Nullable
import androidx.work.WorkInfo

data class WorkUiState(
    val state: WorkInfo.State? = null,
    val outputData:String?=null,
    val errorMessage:String?=null,

)
