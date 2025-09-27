package com.example.quickcontact.data.repository

import com.example.quickcontact.data.api.ContactApiService
import com.example.quickcontact.data.local.ContactDao
import com.example.quickcontact.data.local.toDomain
import com.example.quickcontact.data.local.toEntity
import com.example.quickcontact.data.model.ContactMapper.toDomain
import com.example.quickcontact.data.model.ContactMapper.toCreateRequest
import com.example.quickcontact.data.model.ContactMapper.toUpdateRequest
import com.example.quickcontact.domain.model.Contact
import com.example.quickcontact.domain.repository.ContactRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import javax.inject.Inject

class ContactRepositoryImpl @Inject constructor(
    private val apiService: ContactApiService,
    private val contactDao: ContactDao
) : ContactRepository {

    private val apiKey = "260c20a7-2a5d-43cb-b0ec-0348b5445776"

    override suspend fun getAllContactsFromRemote(): Result<List<Contact>> {
        return try {
            val response = apiService.getAllUsers(apiKey)
            if (response.isSuccessful && response.body()?.success == true) {
                val users = response.body()?.data?.users ?: emptyList()
                Result.success(users.toDomain())
            } else {
                Result.failure(Exception("API Error: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getContactByIdFromRemote(id: String): Result<Contact> {
        return try {
            val response = apiService.getUserById(apiKey, id)
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let { user ->
                    Result.success(user.toDomain())
                } ?: Result.failure(Exception("User not found"))
            } else {
                Result.failure(Exception("API Error: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createContact(contact: Contact): Result<Contact> {
        return try {
            android.util.Log.d("ContactRepo", "Creating contact: ${contact.firstName} ${contact.lastName}")
            val request = contact.toCreateRequest()
            android.util.Log.d("ContactRepo", "Request: firstName=${request.firstName}, lastName=${request.lastName}, phone=${request.phoneNumber}")

            val response = apiService.createUser(apiKey, request)
            android.util.Log.d("ContactRepo", "Response code: ${response.code()}")
            android.util.Log.d("ContactRepo", "Response success: ${response.body()?.success}")

            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let { user ->
                    val createdContact = user.toDomain()
                    //register in local database
                    contactDao.insertContact(createdContact.toEntity())
                    android.util.Log.d("ContactRepo", "Contact created successfully: ${createdContact.id}")
                    Result.success(createdContact)
                } ?: Result.failure(Exception("Create failed - no data"))
            } else {
                val errorMessage = "API Error: ${response.code()} - ${response.message()}"
                android.util.Log.e("ContactRepo", errorMessage)
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            android.util.Log.e("ContactRepo", "Exception: ${e.message}", e)
            Result.failure(e)
        }
    }
    override suspend fun updateContact(id: String, contact: Contact): Result<Contact> {
        return try {
            val request = contact.toUpdateRequest()
            val response = apiService.updateUser(apiKey, id, request)
            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let { user ->
                    val updatedContact = user.toDomain()
                    // update local database
                    contactDao.updateContact(updatedContact.toEntity())
                    Result.success(updatedContact)
                } ?: Result.failure(Exception("Update failed"))
            } else {
                Result.failure(Exception("API Error: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteContact(id: String): Result<Unit> {
        return try {
            val response = apiService.deleteUser(apiKey, id)
            if (response.isSuccessful) {
                // delete from local database
                contactDao.deleteContact(id)
                Result.success(Unit)
            } else {
                Result.failure(Exception("API Error: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun uploadImage(imageByteArray: ByteArray): Result<String> {
        return try {
            val requestFile = imageByteArray.toRequestBody("image/*".toMediaTypeOrNull())
            val body = MultipartBody.Part.createFormData("image", "image.jpg", requestFile)
            val response = apiService.uploadImage(apiKey, body)

            if (response.isSuccessful && response.body()?.success == true) {
                response.body()?.data?.let { uploadResponse ->
                    Result.success(uploadResponse.imageUrl)
                } ?: Result.failure(Exception("Upload failed"))
            } else {
                Result.failure(Exception("API Error: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getAllContactsFromLocal(): Flow<List<Contact>> {
        return contactDao.getAllContacts().map { entities ->
            entities.toDomain()
        }
    }

    override suspend fun insertContactToLocal(contact: Contact) {
        contactDao.insertContact(contact.toEntity())
    }

    override suspend fun updateContactInLocal(contact: Contact) {
        contactDao.updateContact(contact.toEntity())
    }

    override suspend fun deleteContactFromLocal(id: String) {
        contactDao.deleteContact(id)
    }

    override  fun searchContacts(query: String): Flow<List<Contact>> {
        return contactDao.searchContacts(query).map { entities ->
            entities.toDomain()
        }
    }



    override suspend fun syncContacts(): Result<Unit> {
        return try {
            val remoteResult = getAllContactsFromRemote()
            remoteResult.fold(
                onSuccess = { contacts ->
                    contactDao.insertContacts(contacts.map { it.toEntity() })
                    Result.success(Unit)
                },
                onFailure = { exception ->
                    Result.failure(exception)
                }
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
