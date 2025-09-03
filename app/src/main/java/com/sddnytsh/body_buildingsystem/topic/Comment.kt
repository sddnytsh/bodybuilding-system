package com.sddnytsh.body_buildingsystem.topic

data class Comment(
    val id: Int,
    val author: String,
    val avatarRes: Int,
    val content: String,
    val time: String,
    val likeCount: Int,
    val isLiked: Boolean = false
)
