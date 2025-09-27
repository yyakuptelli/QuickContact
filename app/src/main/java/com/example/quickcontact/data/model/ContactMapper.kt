package com.example.quickcontact.data.model

import com.example.quickcontact.domain.model.Contact

object ContactMapper {

    fun UserResponse.toDomain(): Contact {
        return Contact(
            id = this.id,
            firstName = this.firstName,
            lastName = this.lastName,
            phoneNumber = this.phoneNumber,
            profileImageUrl = this.profileImageUrl,
            isInDeviceContacts = false
        )
    }

    fun Contact.toCreateRequest(): CreateUserRequest {
        return CreateUserRequest(
            firstName = this.firstName,
            lastName = this.lastName,
            phoneNumber = this.phoneNumber,
            profileImageUrl = this.profileImageUrl
        )
    }

    fun Contact.toUpdateRequest(): UpdateUserRequest {
        return UpdateUserRequest(
            firstName = this.firstName,
            lastName = this.lastName,
            phoneNumber = this.phoneNumber,
            profileImageUrl = this.profileImageUrl
        )
    }

    fun List<UserResponse>.toDomain(): List<Contact> {
        return this.map { it.toDomain() }
    }
}