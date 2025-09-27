package com.example.quickcontact.ui.contacts

import com.example.quickcontact.domain.model.Contact

data class ContactsState(
    val contacts: List<Contact> = emptyList(),
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val searchHistory: List<String> = emptyList(),
    val errorMessage: String? = null,
    val isRefreshing: Boolean = false
)