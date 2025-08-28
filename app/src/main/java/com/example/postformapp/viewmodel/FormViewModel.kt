package com.example.postformapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postformapp.data.model.PostRequest
import com.example.postformapp.data.model.PostResponse
import com.example.postformapp.data.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FormViewModel : ViewModel() {

    private val _response = MutableStateFlow<PostResponse?>(null)
    val response: StateFlow<PostResponse?> = _response

    fun submitForm(title: String, body: String, userId: Int) {
        viewModelScope.launch {
            try {
                val request = PostRequest(title, body, userId)
                val result = RetrofitClient.apiService.submitPost(request)
                _response.value = result
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
