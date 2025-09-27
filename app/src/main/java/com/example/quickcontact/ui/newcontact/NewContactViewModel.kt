package com.example.quickcontact.ui.newcontact

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quickcontact.domain.model.Contact
import com.example.quickcontact.domain.usecase.AddContactUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewContactViewModel @Inject constructor(
    private val addContactUseCase: AddContactUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(NewContactState())
    val state: StateFlow<NewContactState> = _state.asStateFlow()

    fun onEvent(event: NewContactEvent) {
        when (event) {
            is NewContactEvent.FirstNameChanged -> {
                _state.value = _state.value.copy(firstName = event.firstName)
            }
            is NewContactEvent.LastNameChanged -> {
                _state.value = _state.value.copy(lastName = event.lastName)
            }
            is NewContactEvent.PhoneNumberChanged -> {
                _state.value = _state.value.copy(phoneNumber = event.phoneNumber)
            }
            is NewContactEvent.ProfileImageChanged -> {
                _state.value = _state.value.copy(profileImageUrl = event.imageUrl)
            }
            is NewContactEvent.SaveContact -> saveContact()
            is NewContactEvent.ClearError -> {
                _state.value = _state.value.copy(errorMessage = null)
            }
            is NewContactEvent.NavigateBack -> {

            }
        }
    }

    private fun saveContact() {
        val currentState = _state.value
        android.util.Log.d("NewContactVM", "saveContact called: ${currentState.firstName} ${currentState.lastName}")

        if (currentState.firstName.isBlank() || currentState.lastName.isBlank()) {
            android.util.Log.d("NewContactVM", "Validation failed - empty names")
            _state.value = currentState.copy(
                errorMessage = "First name and last name are required"
            )
            return
        }

        android.util.Log.d("NewContactVM", "Setting loading state")
        _state.value = currentState.copy(isLoading = true)

        val contact = Contact(
            id = "",
            firstName = currentState.firstName.trim(),
            lastName = currentState.lastName.trim(),
            phoneNumber = currentState.phoneNumber.trim(),
            profileImageUrl = currentState.profileImageUrl
        )

        android.util.Log.d("NewContactVM", "Launching coroutine for contact creation")
        viewModelScope.launch {
            addContactUseCase(contact).fold(
                onSuccess = { createdContact ->
                    android.util.Log.d("NewContactVM", "Contact created successfully")

                    delay(1500)

                    _state.value = _state.value.copy(
                        isLoading = false,
                        isSuccess = true
                    )
                },
                onFailure = { exception ->
                    android.util.Log.e("NewContactVM", "Contact creation failed: ${exception.message}", exception)
                    _state.value = _state.value.copy(
                        isLoading = false,
                        errorMessage = exception.message ?: "Unknown error"
                    )
                }
            )
        }
    }
}