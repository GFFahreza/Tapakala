package com.tapakala.app.ui.main.home

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tapakala.app.R
import com.tapakala.app.firebase.FirestoreService
import com.tapakala.app.ui.story.StoryDetailActivity
import com.tapakala.app.ui.story.SubmitStoryActivity

class HomeFragment : Fragment(R.layout.fragment_home) {

    private val firestoreService = FirestoreService()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.rvLatestStories)
        val btnAddStory = view.findViewById<Button>(R.id.btnAddStory)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // 🔹 LOAD DATA CERITA
        firestoreService.getStories(
            onSuccess = { stories ->
                recyclerView.adapter = StoryAdapter(stories) { story ->
                    val intent = Intent(requireContext(), StoryDetailActivity::class.java)
                    intent.putExtra("title", story.title)
                    intent.putExtra("description", story.description)
                    intent.putExtra("imageUrl", story.imageUrl)
                    startActivity(intent)
                }
            },
            onError = {
                Toast.makeText(
                    requireContext(),
                    "Gagal memuat cerita",
                    Toast.LENGTH_SHORT
                ).show()
            }
        )

        // 🔹 BUKA HALAMAN SUBMIT
        btnAddStory.setOnClickListener {
            val intent = Intent(requireContext(), SubmitStoryActivity::class.java)
            startActivity(intent)
        }
    }
}
