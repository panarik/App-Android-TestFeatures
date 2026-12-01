package com.github.panarik.smartFeatures.activity.mvvm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.github.panarik.smartFeatures.databinding.ActivityMvvmBinding

/**
 * View в MVVM: Activity только подписывается на состояние [MvvmViewModel.uiState]
 * и перерисовывается. Логики и знаний о Model здесь нет.
*/
class MvvmActivity : AppCompatActivity() {

    // Такого класса мы не писали. ActivityMvvmBinding генерирует Android Gradle Plugin
    // на этапе сборки (включено в app/build.gradle: buildFeatures { viewBinding = true }).
    // Правило генерации: имя layout-файла -> имя класса,
    // activity_mvvm.xml -> ActivityMvvmBinding.
    // Класс лежит в app/build/generated/, перегенерируется при каждой сборке,
    // поэтому его нет в src и руками его не правят.
    // Внутри — типизированные ссылки на все View с id из разметки:
    // binding.mvvmSendButton, binding.mvvmInput и т.д. вместо findViewById.
    private lateinit var binding: ActivityMvvmBinding
    private lateinit var viewModel: MvvmViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMvvmBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[MvvmViewModel::class.java]

        // View подписывается на состояние: любое изменение UiState -> перерисовка.
        //
        // Как работает цепочка (механизм LiveData из androidx.lifecycle, писать его самим не нужно):
        //  1. viewModel.uiState — это LiveData: обёртка над данными с подпиской.
        //  2. observe(this) { ... } — подписка. this — Activity как LifecycleOwner:
        //     Android сам отписывает View при destroy экрана, утечек нет.
        //  3. Когда ViewModel делает _uiState.value = новое состояние,
        //     LiveData вызывает этот колбэк на главном потоке.
        //  4. View в ответ просто перерисовывается: render(state).
        //
        // Итого: ViewModel не знает о View — он лишь публикует состояние.
        // Кто и когда подписался — не его дело. Это и есть суть MVVM.
        viewModel.uiState.observe(this) { state ->
            render(state)
        }

        // View только пробрасывает событие в ViewModel, сама ничего не решает.
        binding.mvvmSendButton.setOnClickListener {
            viewModel.onSendMessage(binding.mvvmInput.text.toString())
            binding.mvvmInput.text.clear()
        }
    }

    private fun render(state: MvvmUiState) {
        binding.mvvmHistory.text = state.messages.joinToString("\n")
        binding.mvvmCounter.text = "Сообщений: ${state.messagesCount}"
    }
}
