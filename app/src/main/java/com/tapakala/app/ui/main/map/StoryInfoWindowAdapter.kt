package com.tapakala.app.ui.main.map

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.Marker
import com.tapakala.app.R

class StoryInfoWindowAdapter(
    private val context: Context
) : GoogleMap.InfoWindowAdapter {

    override fun getInfoWindow(marker: Marker): View? {
        // Gunakan default frame Google Maps
        return null
    }

    override fun getInfoContents(marker: Marker): View {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.info_window_story, null)

        val title = view.findViewById<TextView>(R.id.tvTitle)
        val desc = view.findViewById<TextView>(R.id.tvDescription)

        title.text = marker.title
        desc.text = marker.snippet

        // ⚠️ TIDAK load image di InfoWindow
        // Karena InfoWindow bersifat statis dan tidak mendukung async image loading

        return view
    }
}
