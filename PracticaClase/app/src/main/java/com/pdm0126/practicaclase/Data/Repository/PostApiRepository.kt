package com.pdm0126.practicaclase.Data.Repository

import com.pdm0126.practicaclase.Data.Api.KtorClient
import com.pdm0126.practicaclase.Data.Posts.PostDTO
import com.pdm0126.practicaclase.Data.Posts.PostPostDTO
import com.pdm0126.practicaclase.Data.Posts.toModel
import com.pdm0126.practicaclase.Model.Posts
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class PostApiRepository : PostRepository {

    override suspend fun getPosts(): Result<List<Posts>> {
        try {

            val response: List<PostDTO> = KtorClient.client.get("posts").body()

            return Result.success(response.map { postDTO -> postDTO.toModel() })

        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

    override suspend fun createPost(title: String, body: String): Result<PostDTO> {
        try {
            val request = PostPostDTO(
                title = title,
                body = body,
                idUsuario = 1
            )

            val response: PostPostDTO = KtorClient.client
                .post("https://jsonplaceholder.typicode.com/posts") {
                    contentType(ContentType.Application.Json)
                    setBody(request)
                }
                .body()

            return Result.success(response)
        } catch (e: Exception) {
            Log.e("PostRepository", "Error al crear post: ${e.message}")
            return Result.failure(e)
        }
    }
}