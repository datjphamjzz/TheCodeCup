package com.example.thecodecup.ui.screen.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.thecodecup.data.model.UserProfile
import com.example.thecodecup.data.local.ThemePreferences
import com.example.thecodecup.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.thecodecup.TheCodeCupApplication

class ProfileViewModel(
    private val userRepository: UserRepository,
    val themePreferences: ThemePreferences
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

    fun toggleDarkMode() {
        themePreferences.toggleDarkMode()
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as TheCodeCupApplication)
                val container = application.container
                ProfileViewModel(
                    userRepository = container.userRepository,
                    themePreferences = container.themePreferences
                )
            }
        }
    }
}
