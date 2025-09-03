package com.sddnytsh.body_buildingsystem.topic

data class ExerciseRecord(
    val id: Int,
    val exerciseId: Int,
    val exerciseName: String,
    val duration: Long,
    val speed: Float?,
    val heartRate: Int?,
    val startTime: Long,
    val endTime: Long
)
