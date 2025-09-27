package com.example.quickcontact.ui.profile

sealed class ProfileEvent {
    object DeleteContact : ProfileEvent()
    object EditContact : ProfileEvent()
    object SaveToPhone : ProfileEvent()
    object ChangePhoto : ProfileEvent()
}