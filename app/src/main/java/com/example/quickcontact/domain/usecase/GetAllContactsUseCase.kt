package com.example.quickcontact.domain.usecase

import com.example.quickcontact.domain.model.Contact
import com.example.quickcontact.domain.repository.ContactRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllContactsUseCase @Inject constructor(
    private val repository: ContactRepository
) {
    operator fun invoke(): Flow<List<Contact>> {
        return repository.getAllContactsFromLocal()
    }

    suspend fun refresh(): Result<Unit> {
        return repository.syncContacts()
    }
}