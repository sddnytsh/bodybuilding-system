package com.sddnytsh.body_buildingsystem.topic

data class Profile(
    val id: Long,
    val username: String,
    val bio: String,
    val avatar: String,
    val gender: String,
    val height: Int,
    val weight: Int,
    val birthday: String,
    val location: String
)
