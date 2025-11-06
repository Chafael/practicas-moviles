package com.activity.chafael.examenu2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.activity.chafael.examenu2.data.database.AppDatabase
import com.activity.chafael.examenu2.data.database.UserEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FormViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).userDao()

    private val _users = MutableStateFlow<List<UserEntity>>(emptyList())
    val users: StateFlow<List<UserEntity>> = _users

    init {
        viewModelScope.launch {
            dao.getAllUsers().collect { _users.value = it }
        }
    }

    fun addUser(nombre: String, email: String, edad: Int) {
        viewModelScope.launch {
            dao.insertUser(UserEntity(nombre = nombre, email = email, edad = edad))
        }
    }
}