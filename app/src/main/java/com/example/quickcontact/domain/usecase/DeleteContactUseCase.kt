package com.example.quickcontact.domain.usecase

import com.example.quickcontact.domain.repository.ContactRepository
import javax.inject.Inject

class DeleteContactUseCase @Inject constructor(
    private val repository: ContactRepository
) {
    suspend operator fun invoke(id: String): Result<Unit> {
        return repository.deleteContact(id)
    }
}