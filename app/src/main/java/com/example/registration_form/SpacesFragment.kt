package com.example.registration_form

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment

class SpacesFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_spaces, container, false)

        val frontendCard = view.findViewById<LinearLayout>(R.id.frontend_card)
        val androidCard = view.findViewById<LinearLayout>(R.id.android_card)
        val aiCard = view.findViewById<LinearLayout>(R.id.ai_card)

        frontendCard.setOnClickListener {
            openChatRoom("Frontend Devs Community")
        }

        androidCard.setOnClickListener {
            openChatRoom("Android Coders Space")
        }

        aiCard.setOnClickListener {
            openChatRoom("AI/ML Learners Group")
        }

        return view
    }

    private fun openChatRoom(communityName: String) {
        val intent = Intent(requireContext(), ChatRoomActivity::class.java)
        intent.putExtra("COMMUNITY_NAME", communityName)
        startActivity(intent)
    }
}

