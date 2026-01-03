package com.tapakala.app.firebase

import com.google.firebase.firestore.FirebaseFirestore
import com.tapakala.app.model.Story

class FirestoreService {

    private val db = FirebaseFirestore.getInstance()

    fun getStories(
        onSuccess: (List<Story>) -> Unit,
        onError: (Exception) -> Unit
    ) {
        db.collection("stories")
            .orderBy("createdAt")
            .get()
            .addOnSuccessListener { snapshot ->
                val stories = snapshot.documents.mapNotNull { doc ->
                    doc.toObject(Story::class.java)
                }
                onSuccess(stories)
            }
            .addOnFailureListener { e ->
                onError(e)
            }
    }
}
