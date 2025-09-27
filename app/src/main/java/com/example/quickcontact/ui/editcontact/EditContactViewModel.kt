package com.example.quickcontact.ui.editcontact

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quickcontact.domain.model.Contact
import com.example.quickcontact.domain.usecase.GetAllContactsUseCase
import com.example.quickcontact.domain.usecase.UpdateContactUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditContactViewModel @Inject constructor(
    private val getAllContactsUseCase: GetAllContactsUseCase,
    private val updateContactUseCase: UpdateContactUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(EditContactState())
    val state: StateFlow<EditContactState> = _state.asStateFlow()

    private var contactId: String = ""

    fun loadContact(id: String) {
        contactId = id
        _state.value = _state.value.copy(isLoading = true)

        viewModelScope.launch {
            getAllContactsUseCase().collect { contacts ->
                val contact = contacts.find { it.id == id }
                contact?.let {
                    _state.value = _state.value.copy(
                        firstName = it.firstName,
                        lastName = it.lastName,
                        phoneNumber = it.phoneNumber,
                        profileImageUrl = it.profileImageUrl,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun onEvent(event: EditContactEvent) {
        when (event) {
            is EditContactEvent.FirstNameChanged -> {
                _state.value = _state.value.copy(firstName = event.firstName)
            }
            is EditContactEvent.LastNameChanged -> {
                _state.value = _state.value.copy(lastName = event.lastName)
            }
            is EditContactEvent.PhoneNumberChanged -> {
                _state.value = _state.value.copy(phoneNumber = event.phoneNumber)
            }
            is EditContactEvent.ProfileImageChanged -> {
                _state.value = _state.value.copy(profileImageUrl = event.imageUrl)
            }
            is EditContactEvent.SaveContact -> saveContact()
            is EditContactEvent.ClearError -> {
                _state.value = _state.value.copy(errorMessage = null)
            }
        }
    }

    private fun saveContact() {
        val currentState = _state.value

        if (currentState.firstName.isBlank() || currentState.lastName.isBlank()) {
            _state.value = currentState.copy(
                errorMessage = "First name and last name are required"
            )
            return
        }

        _state.value = currentState.copy(isLoading = true)

        val contact = Contact(
            id = contactId,
            firstName = currentState.firstName.trim(),
            lastName = currentState.lastName.trim(),
            phoneNumber = currentState.phoneNumber.trim(),
            profileImageUrl = currentState.profileImageUrl
        )

        viewModelScope.launch {
            updateContactUseCase(contactId, contact).fold(
                onSuccess = {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        isSuccess = true
                    )
                },
                onFailure = { exception ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        errorMessage = exception.message
                    )
                }
            )
        }
    }
}