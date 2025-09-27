package com.example.quickcontact.ui.contacts

import com.example.quickcontact.domain.model.Contact

sealed class ContactsEvent {
    object LoadContacts : ContactsEvent()
    object RefreshContacts : ContactsEvent()
    data class SearchContacts(val query: String) : ContactsEvent()
    data class DeleteContact(val contactId: String) : ContactsEvent()
    data class SelectContact(val contact: Contact) : ContactsEvent()
    object ClearError : ContactsEvent()

    data class RemoveHistoryItem(val query: String) : ContactsEvent()
    object ClearHistory : ContactsEvent()
}
