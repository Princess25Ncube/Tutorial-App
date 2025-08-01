package com.example.registration_form

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment

class CourseDetailFragment : Fragment() {

    companion object {
        fun newInstance(courseName: String): CourseDetailFragment {
            val fragment = CourseDetailFragment()
            val bundle = Bundle()
            bundle.putString("courseName", courseName)
            fragment.arguments = bundle
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_coursedetail, container, false)
        val courseName = arguments?.getString("courseName") ?: "Course"

        view.findViewById<TextView>(R.id.course_title).text = courseName

        view.findViewById<ImageView>(R.id.back_button).setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        val videos = getLinks(courseName, "videos")
        val webLinks = getLinks(courseName, "web")
        val docs = getLinks(courseName, "docs")
        val readings = getLinks(courseName, "readings")

        addLinksToLayout(view.findViewById(R.id.video_links), videos)
        addLinksToLayout(view.findViewById(R.id.web_links), webLinks)
        addLinksToLayout(view.findViewById(R.id.documentary_links), docs)
        addLinksToLayout(view.findViewById(R.id.reading_links), readings)

        return view
    }

    private fun addLinksToLayout(layout: LinearLayout, links: List<Pair<String, String>>) {
        for ((label, url) in links) {
            val textView = TextView(requireContext())
            textView.text = label
            textView.setTextColor(resources.getColor(android.R.color.holo_blue_light, null))
            textView.textSize = 16f
            textView.setPadding(8, 8, 8, 8)
            textView.setOnClickListener {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
            }
            layout.addView(textView)
        }
    }

    private fun getLinks(course: String, type: String): List<Pair<String, String>> {
        return when (course.lowercase()) {

            "java programming" -> when (type) {
                "videos" -> listOf(
                    "Intro to Java" to "https://youtu.be/8cm1x4bC610",
                    "Java OOP" to "https://youtu.be/3u1fu6f8Hto",
                    "Java GUI" to "https://youtu.be/Kmgo00avvEw",
                    "Exception Handling" to "https://youtu.be/tG2CjU8EvDg",
                    "Java File I/O" to "https://youtu.be/8zZ3fjQlNbM"
                )

                "web" -> listOf(
                    "Java Docs" to "https://docs.oracle.com/javase/8/docs/",
                    "W3Schools Java" to "https://www.w3schools.com/java/",
                    "Java Wiki" to "https://en.wikipedia.org/wiki/Java_(programming_language)",
                    "Java GeeksForGeeks" to "https://www.geeksforgeeks.org/java/",
                    "Java TutorialsPoint" to "https://www.tutorialspoint.com/java/index.htm"
                )

                "docs" -> listOf(
                    "Java SE Docs" to "https://docs.oracle.com/javase/specs/",
                    "Java Memory Model" to "https://www.cs.umd.edu/~pugh/java/memoryModel/",
                    "Java Whitepaper" to "https://www.oracle.com/java/technologies/whitepapers.html"
                )

                "readings" -> listOf(
                    "Effective Java PDF" to "https://ptgmedia.pearsoncmg.com/images/9780134685991/samplepages/0134685997.pdf",
                    "Thinking in Java" to "https://archive.org/details/Thinking_in_Java_4th_Edition",
                    "Java Notes for Beginners" to "https://cs-fundamentals.com/java-programming-notes",
                    "OOP Concepts" to "https://www.freecodecamp.org/news/object-oriented-programming-concepts-21bb035f7260/",
                    "Java Bookshelf" to "https://www.javabookclub.com/"
                )

                else -> emptyList()
            }

            "kotlin for android" -> when (type) {
                "videos" -> listOf(
                    "Kotlin Crash Course" to "https://youtu.be/F9UC9DY-vIU",
                    "Kotlin Android Basics" to "https://youtu.be/cXvZobZepBM",
                    "Kotlin Functions & Null Safety" to "https://youtu.be/_zQe3sbCq9c",
                    "Kotlin Lists & Maps" to "https://youtu.be/b4kzN9p3O5Q",
                    "Coroutines in Android" to "https://youtu.be/F9UC9DY-vIU"
                )

                "web" -> listOf(
                    "Kotlin Lang Docs" to "https://kotlinlang.org/docs/home.html",
                    "Kotlin Android Guides" to "https://developer.android.com/kotlin",
                    "Kotlin GeeksForGeeks" to "https://www.geeksforgeeks.org/kotlin-programming-language/",
                    "JetBrains Kotlin Blog" to "https://blog.jetbrains.com/kotlin/",
                    "W3Schools Kotlin" to "https://www.w3schools.com/kotlin/"
                )

                "docs" -> listOf(
                    "Kotlin API Reference" to "https://kotlinlang.org/api/latest/jvm/stdlib/",
                    "Jetpack Compose Docs" to "https://developer.android.com/jetpack/compose/documentation",
                    "Android Kotlin Samples" to "https://github.com/android/kotlin-samples"
                )

                "readings" -> listOf(
                    "Kotlin for Android Devs" to "https://antonioleiva.com/kotlin-android-developers-book/",
                    "Kotlin Handbook" to "https://kotlinlang.org/docs/kotlin-docs.pdf",
                    "Kotlin Koans" to "https://play.kotlinlang.org/koans/overview",
                    "Kotlin in Action (Book)" to "https://www.manning.com/books/kotlin-in-action",
                    "Kotlin Cheat Sheet" to "https://www.codecademy.com/learn/learn-kotlin"
                )

                else -> emptyList()
            }

            "python for beginners" -> when (type) {
                "videos" -> listOf(
                    "Python Crash Course" to "https://youtu.be/kqtD5dpn9C8",
                    "Python Loops & Functions" to "https://youtu.be/TqPzwenhMj0",
                    "Python for Data Science" to "https://youtu.be/r-uOLxNrNk8",
                    "Python GUI with Tkinter" to "https://youtu.be/YXPyB4XeYLA",
                    "Python Projects for Beginners" to "https://youtu.be/_uQrJ0TkZlc"
                )

                "web" -> listOf(
                    "Python Official Docs" to "https://docs.python.org/3/",
                    "W3Schools Python" to "https://www.w3schools.com/python/",
                    "Real Python" to "https://realpython.com/",
                    "Python GeeksForGeeks" to "https://www.geeksforgeeks.org/python-programming-language/",
                    "Python TutorialsPoint" to "https://www.tutorialspoint.com/python/index.htm"
                )

                "docs" -> listOf(
                    "Python Style Guide (PEP8)" to "https://pep8.org/",
                    "Python Language Reference" to "https://docs.python.org/3/reference/",
                    "Python StdLib Docs" to "https://docs.python.org/3/library/index.html"
                )

                "readings" -> listOf(
                    "Automate the Boring Stuff" to "https://automatetheboringstuff.com/",
                    "Python for Everybody" to "https://www.py4e.com/book.php",
                    "Think Python" to "https://greenteapress.com/wp/think-python-2e/",
                    "Fluent Python (Preview)" to "https://www.oreilly.com/library/view/fluent-python/9781491946237/",
                    "Full Stack Python" to "https://www.fullstackpython.com/"
                )

                else -> emptyList()
            }

            "android development" -> when (type) {
                "videos" -> listOf(
                    "Intro to Android Studio" to "https://youtu.be/fis26HvvDII",
                    "Activities & Fragments" to "https://youtu.be/Btb1z8FIvFY",
                    "RecyclerView Tutorial" to "https://youtu.be/18VcnYN5_LM",
                    "Android Navigation Component" to "https://youtu.be/SfZBq1AfgbM",
                    "Jetpack Compose Basics" to "https://youtu.be/8JP3G5TwS3Q"
                )

                "web" -> listOf(
                    "Android Dev Guide" to "https://developer.android.com/guide",
                    "Android API Reference" to "https://developer.android.com/reference",
                    "Material Design Docs" to "https://m3.material.io/",
                    "MindOrks Android" to "https://mindorks.com/android-tutorial",
                    "Android Jetpack" to "https://developer.android.com/jetpack"
                )

                "docs" -> listOf(
                    "Android Architecture Guide" to "https://developer.android.com/jetpack/guide",
                    "Official Compose Docs" to "https://developer.android.com/jetpack/compose/documentation",
                    "Android Performance Docs" to "https://developer.android.com/topic/performance"
                )

                "readings" -> listOf(
                    "Android Dev Roadmap" to "https://github.com/androiddevnotes/awesome-android-development",
                    "Professional Android (Book)" to "https://www.wiley.com/en-us/Professional+Android%2C+4th+Edition-p-9781118949528",
                    "CodePath Android Guides" to "https://guides.codepath.com/android",
                    "Android Weekly" to "https://androidweekly.net/",
                    "RayWenderlich Android" to "https://www.raywenderlich.com/android"
                )

                else -> emptyList()
            }

            else -> emptyList()
        }
    }
}

