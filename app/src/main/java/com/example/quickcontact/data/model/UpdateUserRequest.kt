package com.example.quickcontact.data.model

import com.google.gson.annotations.SerializedName

data class UpdateUserRequest(
    @SerializedName("firstName")
    val firstName: String,
    @SerializedName("lastName")
    val lastName: String,
    @SerializedName("phoneNumber")
    val phoneNumber: String,
    @SerializedName("profileImageUrl")
    val profileImageUrl: String? = null
)