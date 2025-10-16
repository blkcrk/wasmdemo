package useCase

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


data class GreetingUiState(
    val name: String = "",
    val message: String = "",
)

class GreetingViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(GreetingUiState())
    val uiState: StateFlow<GreetingUiState> = _uiState.asStateFlow()

    fun onNameChanged(newName: String) {
        _uiState.value = if (newName.isNotBlank()) {
            _uiState.value.copy(name = newName, message = "Hello, $newName!" )
        } else {
            _uiState.value.copy(message = "Please enter a name!" )
        }
    }

}