package ru.omgtu.firsttry

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.OnBackPressedCallback

class MainActivity : AppCompatActivity(), NavigationListener2 {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Обработка кнопки "Назад"
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (supportFragmentManager.backStackEntryCount > 0) {
                    supportFragmentManager.popBackStack()
                } else {
                    finish()
                }
            }
        })

        // При первом запуске показываем NavigationFragment (главное меню)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, NavigationFragment())
                .commit()
        }
    }

    // ========== Методы NavigationListener2 ==========

    override fun showLinearChat() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, ChatLinearFragment())
            .addToBackStack("linear_chat")
            .commit()
    }

    // Остальные методы больше не нужны, но интерфейс требует их реализовать
    // Делаем их пустыми (или удалим интерфейс позже)
    override fun showConstraintChat() {
        // Не используется
    }

    override fun showImageViewer() {
        // Не используется
    }

    override fun showButtons() {
        // Не используется
    }

    override fun showGridLayout() {
        // Не используется
    }
}