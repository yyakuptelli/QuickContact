package com.example.quickcontact.data.model

import com.google.gson.annotations.SerializedName

data class UserListResponse(
    @SerializedName("users")
    val users: List<UserResponse>
)

data class UserListResponseSuccessDto(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("messages")
    val messages: List<String>?,
    @SerializedName("data")
    val data: UserListResponse?,
    @SerializedName("status")
    val status: Int
)