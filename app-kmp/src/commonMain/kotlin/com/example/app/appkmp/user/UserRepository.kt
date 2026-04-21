package com.example.app.appkmp.user

import com.example.app.appkmp.platform.backendBaseUrl
import com.example.app.shared.user.UserDTO
import com.example.app.shared.user.validationMessages
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

data class UserSnapshot(
    val user: UserDTO,
    val sourceLabel: String,
    val warning: String? = null,
)

class UserRepository(
    private val httpClient: HttpClient,
    private val apiBaseUrl: String = backendBaseUrl(),
) {
    suspend fun loadFeaturedUser(): UserSnapshot {
        val response = runCatching {
            val remoteUser = httpClient.get("$apiBaseUrl/api/users/sample").body<UserDTO>()
            val validationErrors = remoteUser.validationMessages()

            check(validationErrors.isEmpty()) {
                "Shared validator rejected backend payload: ${validationErrors.joinToString()}"
            }

            UserSnapshot(
                user = remoteUser,
                sourceLabel = "Backend API",
            )
        }

        return response.getOrElse { failure ->
            UserSnapshot(
                user = UserDTO(
                    id = "fallback-001",
                    displayName = "Offline Watta",
                    email = "offline@example.com",
                    bio = "백엔드가 연결되지 않아 shared 모듈의 기본 UserDTO를 대신 보여주고 있습니다.",
                    level = 3,
                ),
                sourceLabel = "App KMP fallback",
                warning = failure.message ?: "Unknown networking error",
            )
        }
    }

    fun close() {
        httpClient.close()
    }
}
