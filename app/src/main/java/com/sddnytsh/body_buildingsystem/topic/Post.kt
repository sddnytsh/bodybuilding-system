package com.sddnytsh.body_buildingsystem.topic

import com.sddnytsh.body_buildingsystem.R

data class Post(
    val id: Int,
    val author: String,
    val avatarRes: Int = R.drawable.person,
    val title: String,
    val content: String,
    val time: String,
    val likeCount: Int,
    val favoriteCount: Int,
    val commentCount: Int,
    val isLiked: Boolean = false,
    val isFavorited: Boolean = false
)
