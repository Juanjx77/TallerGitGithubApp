package com.example.instagram.data

import com.example.instagram.model.Post
import com.example.instagram.model.Story

object DataSource {

    fun getPosts(): List<Post> = listOf(

        Post(
            id = 1,
            username = "android_developer",
            profileImageUrl = "https://picsum.photos/seed/user1/200/200",
            imageUrl = "https://picsum.photos/seed/post1/800/800",
            likes = 1200,
            caption = "Explorando Jetpack Compose #Android"
        ),

        Post(
            id = 2,
            username = "kotlin_ninja",
            profileImageUrl = "https://picsum.photos/seed/user2/200/200",
            imageUrl = "https://picsum.photos/seed/post2/800/800",
            likes = 847,
            caption = "Data classes son increíbles",
            isLiked = true
        ),

        Post(
            id = 3,
            username = "compose_ui",
            profileImageUrl = "https://picsum.photos/seed/user3/200/200",
            imageUrl = "https://picsum.photos/seed/post3/800/800",
            likes = 3456,
            caption = "Jetpack Compose ❤️"
        )
    )

    fun getStories(): List<Story> = listOf(

        Story(
            id = 1,
            username = "Tu historia",
            profileImageUrl = "https://picsum.photos/seed/s1/200/200",
            hasSeen = false
        ),

        Story(
            id = 2,
            username = "android_dev",
            profileImageUrl = "https://picsum.photos/seed/s2/200/200",
            hasSeen = false
        ),

        Story(
            id = 3,
            username = "kotlin_fan",
            profileImageUrl = "https://picsum.photos/seed/s3/200/200",
            hasSeen = false
        )
    )
}
