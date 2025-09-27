package com.example.quickcontact.ui.profile

import com.example.quickcontact.domain.model.Contact

data class ProfileState(
    val contact: Contact? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)