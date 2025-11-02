package com.adcashpro.app.data.repository

import com.adcashpro.app.data.model.Transaction
import com.adcashpro.app.data.model.TransactionStatus
import com.adcashpro.app.data.model.TransactionType
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    private val transactionsCollection = firestore.collection("transactions")

    suspend fun createTransaction(transaction: Transaction): Result<String> = try {
        val docRef = transactionsCollection.add(transaction).await()
        Result.success(docRef.id)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getUserTransactions(
        userId: String,
        limit: Int = 50
    ): Result<List<Transaction>> = try {
        val snapshot = transactionsCollection
            .whereEqualTo("userId", userId)
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .limit(limit.toLong())
            .get()
            .await()
        
        val transactions = snapshot.documents.mapNotNull { doc ->
            doc.toObject(Transaction::class.java)?.copy(id = doc.id)
        }
        Result.success(transactions)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getTransactionsByType(
        userId: String,
        type: TransactionType
    ): Result<List<Transaction>> = try {
        val snapshot = transactionsCollection
            .whereEqualTo("userId", userId)
            .whereEqualTo("type", type.name)
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .get()
            .await()
        
        val transactions = snapshot.documents.mapNotNull { doc ->
            doc.toObject(Transaction::class.java)?.copy(id = doc.id)
        }
        Result.success(transactions)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun getTotalEarnings(userId: String): Result<Double> = try {
        val snapshot = transactionsCollection
            .whereEqualTo("userId", userId)
            .whereEqualTo("status", TransactionStatus.COMPLETED.name)
            .get()
            .await()
        
        val total = snapshot.documents.sumOf { doc ->
            doc.getDouble("amount") ?: 0.0
        }
        Result.success(total)
    } catch (e: Exception) {
        Result.failure(e)
    }
}
