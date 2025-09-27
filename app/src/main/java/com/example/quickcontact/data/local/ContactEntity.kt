package com.example.quickcontact.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.quickcontact.domain.model.Contact

@Entity(tableName = "contacts")
data class ContactEntity(
    @PrimaryKey
    val id: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profileImageUrl: String?,
    val isInDeviceContacts: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

// Extension functions for conversion
fun ContactEntity.toDomain(): Contact {
    return Contact(
        id = this.id,
        firstName = this.firstName,
        lastName = this.lastName,
        phoneNumber = this.phoneNumber,
        profileImageUrl = this.profileImageUrl,
        isInDeviceContacts = this.isInDeviceContacts
    )
}

fun Contact.toEntity(): ContactEntity {
    return ContactEntity(
        id = this.id,
        firstName = this.firstName,
        lastName = this.lastName,
        phoneNumber = this.phoneNumber,
        profileImageUrl = this.profileImageUrl,
        isInDeviceContacts = this.isInDeviceContacts,
        updatedAt = System.currentTimeMillis()
    )
}

fun List<ContactEntity>.toDomain(): List<Contact> {
    return this.map { it.toDomain() }
}