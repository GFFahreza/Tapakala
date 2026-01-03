package com.tapakala.app.ui.story

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.tapakala.app.databinding.ActivitySubmitStoryBinding
import com.tapakala.app.R

class SubmitStoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySubmitStoryBinding
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                selectedImageUri = result.data?.data
                if (selectedImageUri != null) {
                    binding.imgPreview.setImageURI(selectedImageUri)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySubmitStoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnPickImage.setOnClickListener {
            openGallery()
        }

        binding.btnSubmit.setOnClickListener {
            submitStory()
        }
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        pickImageLauncher.launch(intent)
    }

    private fun submitStory() {
        val title = binding.etTitle.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()

        if (title.isEmpty()) {
            binding.etTitle.error = "Judul tidak boleh kosong"
            return
        }

        if (description.isEmpty()) {
            binding.etDescription.error = "Deskripsi tidak boleh kosong"
            return
        }

        if (selectedImageUri == null) {
            Toast.makeText(this, "Silakan pilih gambar terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

        // 🔹 Saat ini hanya simulasi submit (frontend only)
        Toast.makeText(
            this,
            "Cerita siap disubmit (frontend)",
            Toast.LENGTH_SHORT
        ).show()

        finish()
    }
}
