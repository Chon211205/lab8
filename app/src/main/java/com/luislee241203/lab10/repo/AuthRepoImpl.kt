package com.luislee241203.lab10.repo

import com.luislee241203.lab10.ui.PrefsDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AuthRepositoryImpl(
    private val prefs: PrefsDataStore
) : AuthRepository {

    override val userName: Flow<String?> = prefs.name

    override val isLoggedIn: Flow<Boolean> = prefs.name.map { !it.isNullOrBlank() }

    override suspend fun login(name: String) {
        prefs.saveName(name)
    }

    override suspend fun logout() {
        prefs.clearName()
    }
}
