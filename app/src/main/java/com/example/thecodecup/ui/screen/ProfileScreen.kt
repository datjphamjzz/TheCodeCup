package com.example.thecodecup.ui.screen

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.thecodecup.data.model.UserProfile
import com.example.thecodecup.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _profile = MutableStateFlow<UserProfile?>(null)
    val profile: StateFlow<UserProfile?> = _profile.asStateFlow()

    private val _isEditing = MutableStateFlow(false)
    val isEditing: StateFlow<Boolean> = _isEditing.asStateFlow()

    init {
        viewModelScope.launch {
            userRepository.getProfile().collect { _profile.value = it }
        }
    }

    fun toggleEditing() {
        _isEditing.value = !_isEditing.value
    }

    fun saveProfile(profile: UserProfile) {
        viewModelScope.launch {
            userRepository.saveProfile(profile)
            _isEditing.value = false
        }
    }

    class Factory(
        private val userRepository: UserRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ProfileViewModel(userRepository) as T
        }
    }
}

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel
) {
    // TODO: display/edit user profile with fields (name, email, phone, avatar), edit/save toggle
}
