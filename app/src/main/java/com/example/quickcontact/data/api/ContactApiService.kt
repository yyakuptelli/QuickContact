package com.example.quickcontact.data.api

import com.example.quickcontact.data.model.*
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface ContactApiService {

    @GET("api/User/GetAll")
    suspend fun getAllUsers(
        @Header("ApiKey") apiKey: String
    ): Response<UserListResponseSuccessDto>

    @GET("api/User/{id}")
    suspend fun getUserById(
        @Header("ApiKey") apiKey: String,
        @Path("id") id: String
    ): Response<UserResponseSuccessDto>

    @POST("api/User")
    suspend fun createUser(
        @Header("ApiKey") apiKey: String,
        @Body request: CreateUserRequest
    ): Response<UserResponseSuccessDto>

    @PUT("api/User/{id}")
    suspend fun updateUser(
        @Header("ApiKey") apiKey: String,
        @Path("id") id: String,
        @Body request: UpdateUserRequest
    ): Response<UserResponseSuccessDto>

    @DELETE("api/User/{id}")
    suspend fun deleteUser(
        @Header("ApiKey") apiKey: String,
        @Path("id") id: String
    ): Response<Unit>

    @Multipart
    @POST("api/User/UploadImage")
    suspend fun uploadImage(
        @Header("ApiKey") apiKey: String,
        @Part image: MultipartBody.Part
    ): Response<UploadImageResponseSuccessDto>
}

data class UploadImageResponse(
    @com.google.gson.annotations.SerializedName("imageUrl")
    val imageUrl: String
)

data class UploadImageResponseSuccessDto(
    @com.google.gson.annotations.SerializedName("success")
    val success: Boolean,
    @com.google.gson.annotations.SerializedName("messages")
    val messages: List<String>?,
    @com.google.gson.annotations.SerializedName("data")
    val data: UploadImageResponse?,
    @com.google.gson.annotations.SerializedName("status")
    val status: Int
)