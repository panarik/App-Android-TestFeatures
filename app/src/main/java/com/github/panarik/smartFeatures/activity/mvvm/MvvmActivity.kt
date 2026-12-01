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

    private lateinit var binding: ActivityMvvmBinding
    private lateinit var viewModel: MvvmViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMvvmBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[MvvmViewModel::class.java]

        // View подписывается на состояние: любое изменение UiState -> перерисовка.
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
