package com.pdm0126.practicaclase.Data.Repository

import com.pdm0126.practicaclase.Data.Posts.PostDTO
import com.pdm0126.practicaclase.Data.Posts.PostPostDTO
import com.pdm0126.practicaclase.Model.Posts

interface PostRepository {

    suspend fun getPosts(): Result<List<Posts>>
    suspend fun createPost(title: String, body: String,):Result<PostDTO>
}