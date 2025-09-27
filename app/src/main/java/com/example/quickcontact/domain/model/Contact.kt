package com.example.quickcontact.domain.model

data class Contact(
    val id: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val phoneNumber: String = "",
    val profileImageUrl: String? = null,
    val isInDeviceContacts: Boolean = false
) {
    val fullName: String
        get() = "$firstName $lastName".trim()

    val firstLetter: String
        get() = firstName.firstOrNull()?.uppercase() ?: "#"
}