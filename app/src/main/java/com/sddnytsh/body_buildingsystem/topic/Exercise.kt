package com.sddnytsh.body_buildingsystem.topic

data class Exercise(
    val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val hasSpeed: Boolean,
    val hasHeartRate: Boolean,
    val createdAt: String,
    val updatedAt: String
)