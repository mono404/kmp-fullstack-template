@file:Suppress("FunctionName")

package com.example.app.appkmp.user

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.app.shared.user.UserDTO

@Preview
@Composable
fun UserScreen() {
    if (LocalInspectionMode.current) {
        UserScreen(
            state = previewLoadedUserUiState(),
            onRefresh = {},
        )
        return
    }

    val viewModel = remember { UserViewModel() }
    val state by viewModel.state.collectAsState()

    DisposableEffect(viewModel) {
        onDispose {
            viewModel.dispose()
        }
    }

    UserScreen(
        state = state,
        onRefresh = viewModel::refresh,
    )
}

@Preview
@Composable
private fun UserScreenLoadingPreview() {
    UserScreen(
        state = previewLoadingUserUiState(),
        onRefresh = {},
    )
}

@Preview
@Composable
private fun UserScreenFallbackPreview() {
    UserScreen(
        state = previewFallbackUserUiState(),
        onRefresh = {},
    )
}

@Composable
private fun UserScreen(
    state: UserUiState,
    onRefresh: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = "App Template",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )

        Text(
            text = "app-kmp 모듈이 UI와 앱 로직을 맡고, shared 모듈이 DTO와 validator를 공유합니다.",
            style = MaterialTheme.typography.bodyLarge,
        )

        OutlinedCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("Platform: ${state.platformLabel}", style = MaterialTheme.typography.labelLarge)
                Text("Data source: ${state.sourceLabel}", style = MaterialTheme.typography.labelLarge)

                if (state.isLoading) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        CircularProgressIndicator()
                        Text("백엔드에서 UserDTO를 가져오는 중...")
                    }
                } else {
                    val user = state.user

                    if (user != null) {
                        Text(user.displayName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                        Text("id: ${user.id}")
                        Text("email: ${user.email}")
                        Text("level: ${user.level}")
                        Text(user.bio, style = MaterialTheme.typography.bodyMedium)
                    }
                }

                state.warning?.let { warning ->
                    Text(
                        text = "Warning: $warning",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }
            }
        }

        Button(onClick = onRefresh) {
            Text("Reload Shared DTO")
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

private fun previewLoadedUserUiState(): UserUiState = UserUiState(
    isLoading = false,
    user = previewUser(),
    platformLabel = "Preview",
    sourceLabel = "Shared sample data",
)

private fun previewLoadingUserUiState(): UserUiState = UserUiState(
    isLoading = true,
    user = null,
    platformLabel = "Preview",
    sourceLabel = "Loading...",
)

private fun previewFallbackUserUiState(): UserUiState = UserUiState(
    isLoading = false,
    user = previewUser(
        id = "fallback-preview",
        displayName = "Offline Watta",
        email = "offline@example.com",
        bio = "백엔드 연결이 없어도 preview에서는 shared DTO 기반 화면 구성을 바로 확인할 수 있습니다.",
        level = 3,
    ),
    platformLabel = "Preview",
    sourceLabel = "App KMP fallback",
    warning = "Backend unavailable in preview mode",
)

private fun previewUser(
    id: String = "preview-user-001",
    displayName: String = "App Template",
    email: String = "hello@example.com",
    bio: String = "shared 모듈의 UserDTO와 validator를 그대로 써서 preview에서도 실제 화면과 같은 구조를 확인합니다.",
    level: Int = 7,
): UserDTO = UserDTO(
    id = id,
    displayName = displayName,
    email = email,
    bio = bio,
    level = level,
)
