package com.sddnytsh.body_buildingsystem.topic

import java.time.LocalDate

data class RunData(
    val date: LocalDate,
    val calories: Int,
    val steps: Int,
    val duration: Int,
    val distance: Double
)
