package com.dicoding.myinsight.login


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dicoding.myinsight.pref.UserModel
import com.dicoding.myinsight.pref.UserRepository


import kotlinx.coroutines.launch

class LoginViewModel(private val repository: UserRepository) : ViewModel() {
    fun saveSession(user: UserModel) {
        viewModelScope.launch {
            repository.saveSession(user)
        }
    }
}