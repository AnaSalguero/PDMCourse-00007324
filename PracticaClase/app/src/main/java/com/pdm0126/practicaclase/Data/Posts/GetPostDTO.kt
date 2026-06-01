@file:JvmName("GetPostDTOKt")

package com.pdm0126.practicaclase.Data.Posts
import com.pdm0126.practicaclase.Model.Posts
import kotlinx.serialization.Serializable

@Serializable
data class PostDTO(
    val idUsuario : Int,
    val id : Int,
    val title : String,
    val body : String
)

fun PostDTO.toModel(): Posts {
    return Posts(
        idUsuario = idUsuario,
        id = id,
        title = title,
        body = body
    )
}