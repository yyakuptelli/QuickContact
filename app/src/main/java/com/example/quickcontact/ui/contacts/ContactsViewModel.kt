package com.example.quickcontact.ui.contacts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quickcontact.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactsViewModel @Inject constructor(
    private val getAllContactsUseCase: GetAllContactsUseCase,
    private val searchContactsUseCase: SearchContactsUseCase,
    private val deleteContactUseCase: DeleteContactUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ContactsState())
    val state: StateFlow<ContactsState> = _state.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    private val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        observeContacts()
        loadContacts()
    }

    fun onEvent(event: ContactsEvent) {
        when (event) {
            is ContactsEvent.LoadContacts -> loadContacts()
            is ContactsEvent.RefreshContacts -> refreshContacts()
            is ContactsEvent.SearchContacts -> searchContacts(event.query)
            is ContactsEvent.DeleteContact -> deleteContact(event.contactId)
            is ContactsEvent.SelectContact -> {
            }
            is ContactsEvent.ClearError -> clearError()

            is ContactsEvent.RemoveHistoryItem -> removeHistoryItem(event.query)
            is ContactsEvent.ClearHistory -> clearHistory()
        }
    }

    private fun observeContacts() {
        viewModelScope.launch {
            searchQuery.flatMapLatest { query ->
                if (query.isBlank()) {
                    getAllContactsUseCase()
                } else {
                    searchContactsUseCase(query)
                }
            }.catch { exception ->
                _state.value = _state.value.copy(
                    isLoading = false,
                    errorMessage = exception.message
                )
            }.collect { contacts ->
                _state.value = _state.value.copy(
                    contacts = contacts,
                    isLoading = false,
                    isRefreshing = false
                )
            }
        }
    }

    private fun loadContacts() {
        _state.value = _state.value.copy(isLoading = true)
        viewModelScope.launch {
            getAllContactsUseCase.refresh().fold(
                onSuccess = {
                    // Success handled by observeContacts flow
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

    private fun refreshContacts() {
        _state.value = _state.value.copy(isRefreshing = true)
        loadContacts()
    }

    private fun searchContacts(query: String) {
        _searchQuery.value = query

        _state.update { old ->
            val updatedHistory =
                if (query.isNotBlank() && !old.searchHistory.contains(query)) {
                    listOf(query) + old.searchHistory
                } else old.searchHistory

            old.copy(
                searchQuery = query,
                searchHistory = updatedHistory
            )
        }
    }

    private fun deleteContact(contactId: String) {
        viewModelScope.launch {
            deleteContactUseCase(contactId).fold(
                onSuccess = {
                    // Success handled by observeContacts flow
                },
                onFailure = { exception ->
                    _state.value = _state.value.copy(
                        errorMessage = exception.message
                    )
                }
            )
        }
    }

    private fun clearError() {
        _state.value = _state.value.copy(errorMessage = null)
    }

    private fun removeHistoryItem(query: String) {
        _state.update { old ->
            old.copy(searchHistory = old.searchHistory - query)
        }
    }

    private fun clearHistory() {
        _state.update { it.copy(searchHistory = emptyList()) }
    }
}
