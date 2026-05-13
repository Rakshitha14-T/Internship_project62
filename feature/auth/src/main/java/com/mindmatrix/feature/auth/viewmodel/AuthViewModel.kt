package com.mindmatrix.feature.auth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindmatrix.core.domain.model.AuthState
import com.mindmatrix.core.domain.model.Result
import com.mindmatrix.core.network.firebase.FirebaseAuthDataSource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authDataSource: FirebaseAuthDataSource
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    init {
        if (authDataSource.isLoggedIn()) {
            // Attempt to restore session from current Firebase user
            val firebaseUser = authDataSource.currentUser
            if (firebaseUser != null) {
                _authState.value = AuthState.Success(
                    com.mindmatrix.core.domain.model.User(
                        uid = firebaseUser.uid,
                        displayName = firebaseUser.displayName ?: "",
                        email = firebaseUser.email ?: "",
                        photoUrl = firebaseUser.photoUrl?.toString() ?: ""
                    )
                )
            }
        }
    }

    fun signInWithEmail(email: String, password: String) {
        viewModelScope.launch {
            authDataSource.signInWithEmail(email, password).collectLatest { result ->
                when (result) {
                    is Result.Loading -> _authState.value = AuthState.Loading
                    is Result.Success -> _authState.value = AuthState.Success(
                        com.mindmatrix.core.domain.model.User(
                            uid = result.data.uid,
                            displayName = result.data.displayName ?: "",
                            email = result.data.email ?: "",
                            photoUrl = result.data.photoUrl?.toString() ?: ""
                        )
                    )
                    is Result.Error -> _authState.value = AuthState.Error(result.exception.message ?: "Login Failed")
                }
            }
        }
    }

    fun registerWithEmail(email: String, password: String) {
        viewModelScope.launch {
            authDataSource.registerWithEmail(email, password).collectLatest { result ->
                when (result) {
                    is Result.Loading -> _authState.value = AuthState.Loading
                    is Result.Success -> _authState.value = AuthState.Success(
                        com.mindmatrix.core.domain.model.User(
                            uid = result.data.uid,
                            email = result.data.email ?: ""
                        )
                    )
                    is Result.Error -> _authState.value = AuthState.Error(result.exception.message ?: "Registration Failed")
                }
            }
        }
    }

    fun signInWithGoogle(idToken: String) {
        viewModelScope.launch {
            authDataSource.signInWithGoogle(idToken).collectLatest { result ->
                when (result) {
                    is Result.Loading -> _authState.value = AuthState.Loading
                    is Result.Success -> _authState.value = AuthState.Success(
                        com.mindmatrix.core.domain.model.User(
                            uid = result.data.uid,
                            displayName = result.data.displayName ?: "",
                            email = result.data.email ?: "",
                            photoUrl = result.data.photoUrl?.toString() ?: ""
                        )
                    )
                    is Result.Error -> _authState.value = AuthState.Error(result.exception.message ?: "Google Sign-In Failed")
                }
            }
        }
    }

    fun signOut() {
        authDataSource.signOut()
        _authState.value = AuthState.LoggedOut
    }

    fun resetState() {
        _authState.value = AuthState.Idle
    }
}
