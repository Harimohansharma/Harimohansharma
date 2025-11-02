package com.adcashpro.app.data.repository

import com.adcashpro.app.data.model.WithdrawalRequest
import com.adcashpro.app.data.model.WithdrawalStatus
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WithdrawalRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    private val withdrawalsCollection = firestore.collection("withdrawals")

    suspend fun createWithdrawalRequest(request: WithdrawalRequest): Result<String> = try {
        val docRef = withdrawalsCollection.add(request).await()
        Result.success(docRef.id)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getUserWithdrawals(userId: String): Result<List<WithdrawalRequest>> = try {
        val snapshot = withdrawalsCollection
            .whereEqualTo("userId", userId)
            .orderBy("requestedAt", Query.Direction.DESCENDING)
            .get()
            .await()
        
        val withdrawals = snapshot.documents.mapNotNull { doc ->
            doc.toObject(WithdrawalRequest::class.java)?.copy(id = doc.id)
        }
        Result.success(withdrawals)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getPendingWithdrawals(userId: String): Result<List<WithdrawalRequest>> = try {
        val snapshot = withdrawalsCollection
            .whereEqualTo("userId", userId)
            .whereEqualTo("status", WithdrawalStatus.PENDING.name)
            .get()
            .await()
        
        val withdrawals = snapshot.documents.mapNotNull { doc ->
            doc.toObject(WithdrawalRequest::class.java)?.copy(id = doc.id)
        }
        Result.success(withdrawals)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun updateWithdrawalStatus(
        requestId: String,
        status: WithdrawalStatus
    ): Result<Unit> = try {
        withdrawalsCollection.document(requestId).update(
            mapOf(
                "status" to status.name,
                "processedAt" to System.currentTimeMillis()
            )
        ).await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    companion object {
        const val MINIMUM_WITHDRAWAL = 10.0
    }
}
