package com.tapakala.app.ui.main.profile

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import com.tapakala.app.R
import com.tapakala.app.firebase.FirestoreService

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private val firestoreService = FirestoreService()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvStoryCount = view.findViewById<TextView>(R.id.tvStoryCount)
        val btnAbout = view.findViewById<TextView>(R.id.btnAbout)

        firestoreService.getStories(
            onSuccess = { stories ->
                tvStoryCount.text = stories.size.toString()
            },
            onError = {
                tvStoryCount.text = "0"
            }
        )

        btnAbout.setOnClickListener {
            Snackbar.make(
                view,
                "Tapakala adalah aplikasi pemetaan cerita lokal dan urban legend Indonesia.",
                Snackbar.LENGTH_LONG
            ).show()
        }
    }
}
