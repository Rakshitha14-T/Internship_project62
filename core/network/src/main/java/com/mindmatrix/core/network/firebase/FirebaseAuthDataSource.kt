package com.mindmatrix.core.network.firebase

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.mindmatrix.core.domain.model.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseAuthDataSource @Inject constructor(
    private val auth: FirebaseAuth
) {
    val currentUser: FirebaseUser? get() = auth.currentUser

    fun isLoggedIn(): Boolean = auth.currentUser != null

    fun signInWithEmail(email: String, password: String): Flow<Result<FirebaseUser>> = flow {
        emit(Result.Loading)
        val result = auth.signInWithEmailAndPassword(email, password).await()
        val user = result.user ?: throw Exception("Sign-in failed: user is null")
        emit(Result.Success(user))
    }.catch { e ->
        emit(Result.Error(Exception(e)))
    }

    fun registerWithEmail(email: String, password: String): Flow<Result<FirebaseUser>> = flow {
        emit(Result.Loading)
        val result = auth.createUserWithEmailAndPassword(email, password).await()
        val user = result.user ?: throw Exception("Registration failed: user is null")
        emit(Result.Success(user))
    }.catch { e ->
        emit(Result.Error(Exception(e)))
    }

    fun signInWithGoogle(idToken: String): Flow<Result<FirebaseUser>> = flow {
        emit(Result.Loading)
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        val result = auth.signInWithCredential(credential).await()
        val user = result.user ?: throw Exception("Google sign-in failed")
        emit(Result.Success(user))
    }.catch { e ->
        emit(Result.Error(Exception(e)))
    }

    fun signOut() = auth.signOut()
}
