package com.example.registration_form

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProfileFragment : androidx.fragment.app.Fragment()
{
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragmentprofile, container, false)

        val backButton: ImageView = view.findViewById(R.id.back_button)
        backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        view.findViewById<TextView>(R.id.privacy_policy).setOnClickListener {
            openLink("https://www.bing.com/ck/a?!&&p=739ec12d907fcaabad27a47f09eb1a8a8f9e9b892978878f8dc5f8c7883e2c36JmltdHM9MTc1MDAzMjAwMA&ptn=3&ver=2&hsh=4&fclid=27c66ac2-0e85-65f3-313c-79a10f77648d&psq=privacy+and+policy&u=a1aHR0cHM6Ly9wb2xpY2llcy5nb29nbGUuY29tL3ByaXZhY3k_aGw9ZW4tVVM&ntb=1")
        }

        view.findViewById<TextView>(R.id.additional).setOnClickListener {
            openLink("https://www.cvcc.edu/commonspot/help/content/administrators_reference/additional_settings.htm")
        }

        view.findViewById<TextView>(R.id.help).setOnClickListener {
            openLink("https://help.center/")
        }

        view.findViewById<TextView>(R.id.user).setOnClickListener {
            openLink("https://www.iubenda.com/en/help/172944-user-agreement-template")
        }

        view.findViewById<TextView>(R.id.account).setOnClickListener {
            openLink("https://www.google.com/url?sa=t&rct=j&q=&esrc=s&source=web&cd=&cad=rja&uact=8&ved=2ahUKEwj41MOt7veNAxXVVWwGHc_nHfYQFnoECBcQAQ&url=https%3A%2F%2Fmyaccount.google.com%2Fintro%2Fdata-and-privacy&usg=AOvVaw3FVN6AX3HIrovZKbc61S-V&opi=89978449")
        }

        view.findViewById<TextView>(R.id.accessibility).setOnClickListener {
            openLink("https://www.google.com/url?sa=t&rct=j&q=&esrc=s&source=web&cd=&cad=rja&uact=8&ved=2ahUKEwjo9JO61feNAxWKrlYBHcXNOdcQFnoECDYQAQ&url=https%3A%2F%2Fwww.w3.org%2FWAI%2Ffundamentals%2Faccessibility-intro%2F&usg=AOvVaw0DZNZ1z8wYeGWe0bIstUQs&opi=89978449")
        }

        return view
    }

    private fun openLink(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
}


