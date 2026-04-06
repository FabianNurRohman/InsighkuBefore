package com.dicoding.myinsight.di


import android.content.Context
import com.dicoding.myinsight.pref.UserPreference
import com.dicoding.myinsight.pref.UserRepository
import com.dicoding.myinsight.pref.dataStore


object Injection {
    fun provideRepository(context: Context): UserRepository {
        val pref = UserPreference.getInstance(context.dataStore)
        return UserRepository.getInstance(pref)
    }
}