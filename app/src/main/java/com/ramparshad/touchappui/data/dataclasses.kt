package com.ramparshad.touchappui.data


data class StoryItems(
    val username: String,
    val avatarurl: String

)

data class PostItems(
    val username:String,
    val date: String,
    val likes: String,
    val comments:String,
    val shares: String,
    val imageurl: String,
    val caption: String,
    val showFollow: Boolean= false
)