package com.example.postformapp.data.network

import com.example.postformapp.data.model.PostRequest
import com.example.postformapp.data.model.PostResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("posts")
    suspend fun submitPost(@Body post: PostRequest): PostResponse
}
