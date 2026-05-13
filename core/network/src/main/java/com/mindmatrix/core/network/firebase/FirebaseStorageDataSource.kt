package com.mindmatrix.core.network.firebase

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import com.mindmatrix.core.domain.model.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseStorageDataSource @Inject constructor(
    private val storage: FirebaseStorage
) {
    /**
     * Uploads an image to Firebase Storage.
     * @param localUri  Compressed local Uri of the image.
     * @param storagePath  Remote path, e.g. "waste_reports/{uid}/{filename}"
     * @return Flow emitting Result<String> where String is the download URL.
     */
    fun uploadImage(localUri: Uri, storagePath: String): Flow<Result<String>> = flow {
        emit(Result.Loading)
        val ref = storage.reference.child(storagePath)
        ref.putFile(localUri).await()
        val downloadUrl = ref.downloadUrl.await().toString()
        emit(Result.Success(downloadUrl))
    }.catch { e ->
        emit(Result.Error(Exception(e)))
    }

    /**
     * Deletes an image from Firebase Storage by full path.
     */
    suspend fun deleteImage(storagePath: String): Result<Unit> {
        return try {
            storage.reference.child(storagePath).delete().await()
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}
