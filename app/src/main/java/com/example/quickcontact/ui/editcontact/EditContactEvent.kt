package com.example.quickcontact.ui.editcontact

sealed class EditContactEvent {
    data class FirstNameChanged(val firstName: String) : EditContactEvent()
    data class LastNameChanged(val lastName: String) : EditContactEvent()
    data class PhoneNumberChanged(val phoneNumber: String) : EditContactEvent()
    data class ProfileImageChanged(val imageUrl: String?) : EditContactEvent()
    object SaveContact : EditContactEvent()
    object ClearError : EditContactEvent()
}