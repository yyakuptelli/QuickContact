package com.example.quickcontact.domain.usecase

import com.example.quickcontact.domain.model.Contact
import com.example.quickcontact.domain.repository.ContactRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchContactsUseCase @Inject constructor(
    private val repository: ContactRepository
) {
    operator fun invoke(query: String): Flow<List<Contact>> {
        return repository.searchContacts(query)
    }
}