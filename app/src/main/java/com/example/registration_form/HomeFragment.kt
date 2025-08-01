package com.example.registration_form

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.home, container, false)

        val image1 = view.findViewById<ImageView>(R.id.learning_image1)
        val image2 = view.findViewById<ImageView>(R.id.learning_image2)
        val image3 = view.findViewById<ImageView>(R.id.learning_image3)

        image1.setOnClickListener {
            Toast.makeText(requireContext(), "Build real-world apps with advanced features", Toast.LENGTH_SHORT).show()
            openLink("https://developer.android.com/guide")
        }

        image2.setOnClickListener {
            Toast.makeText(requireContext(), "Master Android UI design and layouts", Toast.LENGTH_SHORT).show()
            openLink("https://developer.android.com/guide/topics/ui")
        }

        image3.setOnClickListener {
            Toast.makeText(requireContext(), "Explore Kotlin and start your app development career", Toast.LENGTH_SHORT).show()
            openLink("https://kotlinlang.org/docs/android-overview.html")
        }

        val profileIcon = view.findViewById<ImageView>(R.id.profile_icon)
        profileIcon.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ProfileFragment())
                .addToBackStack(null)
                .commit()
        }


        return view
    }


    private fun openLink(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
}


