package com.pdm0126.practicaclase.Screens.GetPosts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pdm0126.practicaclase.Data.Repository.PostApiRepository
import com.pdm0126.practicaclase.Data.Repository.PostRepository
import com.pdm0126.practicaclase.Model.Posts
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GetPostsViewModel: ViewModel() {

    private val postRepository : PostRepository = PostApiRepository()
    private val _post = MutableStateFlow<List<Posts>>(emptyList())
    val post = _post.asStateFlow()

    private val _loading = MutableStateFlow<Boolean>(true)
    val loading = _loading.asStateFlow()

    private val _refresh = MutableStateFlow<Boolean>(false)
    val refresh = _refresh.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    init {
        loadPosts()
    }

    fun loadPosts(){
        viewModelScope.launch {
            _error.value = null
            _loading.value = true

            postRepository.getPosts().
            onSuccess {
                posts ->
                _post.value = posts
            }.onFailure {
                error ->
                _error.value = "Parece que ha habido un error, por que no intentas de nuevo?"
            }
            _loading.value = false
        }
    }

    fun refreshPosts(){
        viewModelScope.launch {
            _error.value = null
            _refresh.value = true

            postRepository.getPosts().onSuccess {
                posts ->
                _post.value = posts
            }.onFailure {
                error ->
                _error.value = "Parece que ha habido un error, por que no intentas de nuevo?"
            }
            _refresh.value = false
        }
    }
}