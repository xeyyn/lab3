package ru.omgtu.firsttry

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class ChatLinearFragment : BaseFragment() {

    private lateinit var messagesContainer: LinearLayout
    private lateinit var editMessage: EditText
    private lateinit var btnSend: Button
    private lateinit var scrollView: ScrollView
    private var messageCounter = 1

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_chat_linear, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        messagesContainer = view.findViewById(R.id.messages_container)
        editMessage = view.findViewById(R.id.edit_message)
        btnSend = view.findViewById(R.id.btn_send)
        scrollView = view.findViewById(R.id.scrollView)

        btnSend.setOnClickListener {
            val text = editMessage.text.toString()
            if (text.isNotBlank()) {
                addMessage(text)
                editMessage.text.clear()
                // прокрутка вниз
                scrollView.post { scrollView.fullScroll(ScrollView.FOCUS_DOWN) }
            } else {
                showToast("Введите сообщение")
            }
        }
    }

    private fun addMessage(text: String) {
        val messageView = TextView(requireContext())
        messageView.text = "$text (${messageCounter++})"
        messageView.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        messageView.setPadding(16, 8, 16, 8)
        messagesContainer.addView(messageView)
    }
}