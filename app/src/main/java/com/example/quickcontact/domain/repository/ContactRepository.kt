package com.example.quickcontact.domain.repository

import com.example.quickcontact.domain.model.Contact
import kotlinx.coroutines.flow.Flow

interface ContactRepository {
    // Remote operations
    suspend fun getAllContactsFromRemote(): Result<List<Contact>>
    suspend fun getContactByIdFromRemote(id: String): Result<Contact>
    suspend fun createContact(contact: Contact): Result<Contact>
    suspend fun updateContact(id: String, contact: Contact): Result<Contact>
    suspend fun deleteContact(id: String): Result<Unit>
    suspend fun uploadImage(imageByteArray: ByteArray): Result<String>

    // Local operations
    fun getAllContactsFromLocal(): Flow<List<Contact>>
    suspend fun insertContactToLocal(contact: Contact)
    suspend fun updateContactInLocal(contact: Contact)
    suspend fun deleteContactFromLocal(id: String)

    fun searchContacts(query: String): Flow<List<Contact>>

    // Sync operations
    suspend fun syncContacts(): Result<Unit>
}