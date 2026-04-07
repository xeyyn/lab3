package ru.omgtu.firsttry

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button

interface NavigationListener2 {
    fun showLinearChat()
    fun showConstraintChat()
    fun showImageViewer()
    fun showButtons()
    fun showGridLayout()
}

class NavigationFragment : BaseFragment() {

    private var listener: NavigationListener2? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is NavigationListener2) {
            listener = context
        } else {
            throw RuntimeException("Activity must implement NavigationListener2")
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_navigation, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Только одна кнопка для Linear Chat
        view.findViewById<Button>(R.id.btn_linear).setOnClickListener {
            listener?.showLinearChat()
        }
    }

    override fun onDetach() {
        super.onDetach()
        listener = null
    }
}