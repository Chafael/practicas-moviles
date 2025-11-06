package com.activity.chafael.examenu2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.activity.chafael.examenu2.data.datastore.ThemePreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ThemeViewModel(application: Application) : AndroidViewModel(application) {

    private val preferences = ThemePreferences(application)

    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode

    init {
        viewModelScope.launch {
            preferences.isDarkMode.collect { _isDarkMode.value = it }
        }
    }

    fun toggleTheme(isDark: Boolean) {
        viewModelScope.launch {
            preferences.setDarkMode(isDark)
        }
    }
}