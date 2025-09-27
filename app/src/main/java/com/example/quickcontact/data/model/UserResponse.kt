package com.example.quickcontact.data.model

import com.google.gson.annotations.SerializedName

data class UserResponse(
    @SerializedName("id")
    val id: String,
    @SerializedName("firstName")
    val firstName: String,
    @SerializedName("lastName")
    val lastName: String,
    @SerializedName("phoneNumber")
    val phoneNumber: String,
    @SerializedName("profileImageUrl")
    val profileImageUrl: String?
)

data class UserResponseSuccessDto(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("messages")
    val messages: List<String>?,
    @SerializedName("data")
    val data: UserResponse?,
    @SerializedName("status")
    val status: Int
)