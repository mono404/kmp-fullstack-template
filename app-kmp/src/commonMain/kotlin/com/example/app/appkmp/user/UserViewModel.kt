package com.example.app.appkmp.user

import com.example.app.appkmp.network.createPlatformHttpClient
import com.example.app.appkmp.platform.currentPlatformLabel
import com.example.app.shared.user.UserDTO
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UserUiState(
    val isLoading: Boolean = true,
    val user: UserDTO? = null,
    val platformLabel: String = currentPlatformLabel(),
    val sourceLabel: String = "Loading...",
    val warning: String? = null,
)

class UserViewModel(
    private val repository: UserRepository = UserRepository(createPlatformHttpClient()),
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val mutableState = MutableStateFlow(UserUiState())

    val state: StateFlow<UserUiState> = mutableState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        scope.launch {
            mutableState.update { current ->
                current.copy(
                    isLoading = true,
                    warning = null,
                )
            }

            val snapshot = repository.loadFeaturedUser()

            mutableState.update { current ->
                current.copy(
                    isLoading = false,
                    user = snapshot.user,
                    sourceLabel = snapshot.sourceLabel,
                    warning = snapshot.warning,
                )
            }
        }
    }

    fun dispose() {
        repository.close()
        scope.cancel()
    }
}
