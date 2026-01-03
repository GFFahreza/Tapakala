package com.tapakala.app.ui.main.map

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.tapakala.app.R
import com.tapakala.app.firebase.FirestoreService
import com.tapakala.app.ui.story.StoryDetailActivity

class MapFragment : Fragment(), OnMapReadyCallback {

    private lateinit var googleMap: GoogleMap
    private val firestoreService = FirestoreService()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_map, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mapFragment = childFragmentManager
            .findFragmentById(R.id.map_container) as SupportMapFragment

        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        // Enable zoom controls
        googleMap.uiSettings.isZoomControlsEnabled = true
        googleMap.uiSettings.isZoomGesturesEnabled = true

        // Set custom InfoWindow
        googleMap.setInfoWindowAdapter(
            StoryInfoWindowAdapter(requireContext())
        )

        // Default camera (Indonesia)
        val indonesia = LatLng(-2.5489, 118.0149)
        googleMap.moveCamera(
            CameraUpdateFactory.newLatLngZoom(indonesia, 5f)
        )

        loadStories()
        handleInfoWindowClick()
    }

    private fun loadStories() {
        firestoreService.getStories(
            onSuccess = { stories ->
                stories.forEach { story ->
                    val position = LatLng(story.latitude, story.longitude)

                    val marker = googleMap.addMarker(
                        MarkerOptions()
                            .position(position)
                            .title(story.title)
                            .snippet(story.description)
                    )

                    // 🔴 PENTING: simpan imageUrl di tag
                    marker?.tag = story.imageUrl
                }
            },
            onError = {
                // optional: log error
            }
        )
    }

    private fun handleInfoWindowClick() {
        googleMap.setOnInfoWindowClickListener { marker ->
            val intent = Intent(requireContext(), StoryDetailActivity::class.java)
            intent.putExtra("title", marker.title)
            intent.putExtra("description", marker.snippet)
            intent.putExtra("imageUrl", marker.tag as? String)
            startActivity(intent)
        }
    }
}
