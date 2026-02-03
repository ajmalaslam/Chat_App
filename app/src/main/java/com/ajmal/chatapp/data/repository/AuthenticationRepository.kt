package com.ajmal.chatapp.data.repository

import com.ajmal.chatapp.data.models.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore


import kotlinx.coroutines.tasks.await

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()


    suspend fun login(
        email: String,
        password: String
    ): FirebaseUser {

        try {
            val result = auth.signInWithEmailAndPassword(email, password).await()

            return result.user ?: throw Exception("Authentication failed: user is null")

        } catch (e: FirebaseAuthException) {
            // Let ViewModel/UI decide what to do
            throw e
        }
    }

    suspend fun createUserWithProfile(
        email: String,
        password: String,
        firstName: String,
        lastName: String
    ): Result<Unit> {
        return try {
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()

            val user = authResult.user ?: return Result.failure(Exception("User null"))

            val profile = User(
                uid = user.uid,
                email = email,
                firstName = firstName,
                lastName = lastName
            )

          db.collection("users").document(user.uid).set(profile).await()


            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun logout() {
        auth.signOut()


    }
}
