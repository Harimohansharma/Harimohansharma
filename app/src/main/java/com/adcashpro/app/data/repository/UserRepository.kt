package com.adcashpro.app.data.repository

import com.adcashpro.app.data.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {
    private val usersCollection = firestore.collection("users")

    fun getCurrentUserId(): String? = auth.currentUser?.uid

    suspend fun createUser(user: User): Result<Unit> = try {
        usersCollection.document(user.uid).set(user).await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getUser(userId: String): Result<User?> = try {
        val snapshot = usersCollection.document(userId).get().await()
        val user = snapshot.toObject(User::class.java)
        Result.success(user)
    } catch (e: Exception) {
        Result.failure(e)
    }

    fun observeUser(userId: String): Flow<User?> = callbackFlow {
        val listener = usersCollection.document(userId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val user = snapshot?.toObject(User::class.java)
                trySend(user)
            }
        awaitClose { listener.remove() }
    }

    suspend fun updateBalance(userId: String, amount: Double): Result<Unit> = try {
        firestore.runTransaction { transaction ->
            val userRef = usersCollection.document(userId)
            val snapshot = transaction.get(userRef)
            val currentBalance = snapshot.getDouble("balance") ?: 0.0
            val currentTotal = snapshot.getDouble("totalEarnings") ?: 0.0
            
            transaction.update(userRef, mapOf(
                "balance" to currentBalance + amount,
                "totalEarnings" to currentTotal + amount,
                "updatedAt" to System.currentTimeMillis()
            ))
        }.await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun incrementAdsWatched(userId: String): Result<Unit> = try {
        val userRef = usersCollection.document(userId)
        firestore.runTransaction { transaction ->
            val snapshot = transaction.get(userRef)
            val currentCount = snapshot.getLong("adsWatched")?.toInt() ?: 0
            transaction.update(userRef, mapOf(
                "adsWatched" to currentCount + 1,
                "lastAdWatchDate" to System.currentTimeMillis(),
                "updatedAt" to System.currentTimeMillis()
            ))
        }.await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun updateDailyStreak(userId: String, streak: Int): Result<Unit> = try {
        usersCollection.document(userId).update(
            mapOf(
                "dailyStreak" to streak,
                "updatedAt" to System.currentTimeMillis()
            )
        ).await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun generateReferralCode(userId: String): String {
        val code = userId.take(8).uppercase()
        usersCollection.document(userId).update("referralCode", code).await()
        return code
    }
}
