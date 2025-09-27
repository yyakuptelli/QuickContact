package com.example.quickcontact.ui.newcontact

sealed class NewContactEvent {
    data class FirstNameChanged(val firstName: String) : NewContactEvent()
    data class LastNameChanged(val lastName: String) : NewContactEvent()
    data class PhoneNumberChanged(val phoneNumber: String) : NewContactEvent()
    data class ProfileImageChanged(val imageUrl: String?) : NewContactEvent()
    object SaveContact : NewContactEvent()
    object ClearError : NewContactEvent()
    object NavigateBack : NewContactEvent()
}