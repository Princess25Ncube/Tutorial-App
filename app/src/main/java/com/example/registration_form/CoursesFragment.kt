package com.example.registration_form

import android.os.Bundle
import android.text.TextUtils.replace
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment

class CoursesFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_courses, container, false)

        val javaLayout = view.findViewById<LinearLayout>(R.id.java_card)
        val kotlinLayout = view.findViewById<LinearLayout>(R.id.kotlin_course)
        val pythonLayout = view.findViewById<LinearLayout>(R.id.python_course)
        val androidLayout = view.findViewById<LinearLayout>(R.id.android_course)

        javaLayout.setOnClickListener { openCourseDetail("Java Programming") }
        kotlinLayout.setOnClickListener { openCourseDetail("Kotlin for Android") }
        pythonLayout.setOnClickListener { openCourseDetail("Python for Beginners") }
        androidLayout.setOnClickListener { openCourseDetail("Android Development") }

        return view
    }

    private fun openCourseDetail(courseName: String) {
        val detailFragment = CourseDetailFragment.newInstance(courseName)
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, detailFragment)
            .addToBackStack(null)
            .commit()
    }
}

