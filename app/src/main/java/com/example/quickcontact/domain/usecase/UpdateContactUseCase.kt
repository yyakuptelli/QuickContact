package com.example.quickcontact.domain.usecase

import com.example.quickcontact.domain.model.Contact
import com.example.quickcontact.domain.repository.ContactRepository
import javax.inject.Inject

class UpdateContactUseCase @Inject constructor(
    private val repository: ContactRepository
) {
    suspend operator fun invoke(id: String, contact: Contact): Result<Contact> {
        return repository.updateContact(id, contact)
    }
}