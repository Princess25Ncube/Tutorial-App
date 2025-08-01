package com.example.registration_form

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ChatRoomActivity : AppCompatActivity() {

    private val messages = mutableListOf<Message>()
    private lateinit var adapter: ChatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chatroom)

        val chatTitle = intent.getStringExtra("COMMUNITY_NAME") ?: "Community Chat"
        findViewById<TextView>(R.id.chatroomtitle).text = chatTitle

        val recyclerView = findViewById<RecyclerView>(R.id.chatrecyclerView)
        val messageInput = findViewById<EditText>(R.id.chatinput)
        val sendButton = findViewById<Button>(R.id.sendbutton)

        adapter = ChatAdapter(messages)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        sendButton.setOnClickListener {
            val text = messageInput.text.toString().trim()
            if (text.isNotEmpty()) {
                // Add user message
                messages.add(Message(text, true))
                adapter.notifyItemInserted(messages.size - 1)
                recyclerView.scrollToPosition(messages.size - 1)
                messageInput.text.clear()

                // Simulate bot reply
                recyclerView.postDelayed({
                    val reply = when {
                        text.contains("kotlin", true) -> "Kotlin is great for Android!"
                        text.contains("hello", true) -> "Hi there! How can I help you?"
                        else -> "Thanks for your message!"
                    }
                    messages.add(Message(reply, false)) // Add bot message
                    adapter.notifyItemInserted(messages.size - 1)
                    recyclerView.scrollToPosition(messages.size - 1)
                }, 800)
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }