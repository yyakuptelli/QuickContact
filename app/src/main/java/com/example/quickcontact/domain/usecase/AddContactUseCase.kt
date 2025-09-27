package com.example.quickcontact.domain.usecase

import com.example.quickcontact.domain.model.Contact
import com.example.quickcontact.domain.repository.ContactRepository
import javax.inject.Inject

class AddContactUseCase @Inject constructor(
    private val repository: ContactRepository
) {
    suspend operator fun invoke(contact: Contact): Result<Contact> {
        return repository.createContact(contact)
    }
}