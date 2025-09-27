package com.example.quickcontact.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quickcontact.domain.usecase.GetAllContactsUseCase
import com.example.quickcontact.domain.usecase.DeleteContactUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getAllContactsUseCase: GetAllContactsUseCase,
    private val deleteContactUseCase: DeleteContactUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state: StateFlow<ProfileState> = _state.asStateFlow()

    fun loadContact(contactId: String) {
        _state.value = _state.value.copy(isLoading = true)

        viewModelScope.launch {
            getAllContactsUseCase().collect { contacts ->
                val contact = contacts.find { it.id == contactId }
                _state.value = _state.value.copy(
                    contact = contact,
                    isLoading = false,
                    errorMessage = if (contact == null) "Contact not found" else null
                )
            }
        }
    }

    fun onEvent(event: ProfileEvent, onNavigateBack: () -> Unit = {}) {
        when (event) {
            is ProfileEvent.DeleteContact -> {
                _state.value.contact?.let { contact ->
                    viewModelScope.launch {
                        deleteContactUseCase(contact.id).fold(
                            onSuccess = {
                                onNavigateBack()
                            },
                            onFailure = { exception ->
                                _state.value = _state.value.copy(
                                    errorMessage = exception.message
                                )
                            }
                        )
                    }
                }
            }
            is ProfileEvent.EditContact -> {
                // TODO: Navigate to edit screen
            }
            is ProfileEvent.SaveToPhone -> {
                // TODO: Save to device contacts
            }
            is ProfileEvent.ChangePhoto -> {
                // TODO: Change photo
            }
        }
    }
}