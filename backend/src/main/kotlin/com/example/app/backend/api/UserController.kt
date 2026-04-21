package com.example.app.backend.api

import com.example.app.shared.user.UserDTO
import com.example.app.shared.user.validationMessages
import kotlinx.coroutines.delay
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/users")
class UserController {

    @GetMapping("/sample")
    suspend fun sampleUser(): UserDTO {
        delay(40)

        val sampleUser = UserDTO(
            id = "user-001",
            displayName = "App Template",
            email = "hello@example.com",
            bio = "shared 모듈의 UserDTO를 Spring MVC와 Compose UI가 함께 사용합니다.",
            level = 7,
        )

        val validationErrors = sampleUser.validationMessages()
        if (validationErrors.isNotEmpty()) {
            throw ResponseStatusException(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Shared validator rejected sample payload: ${validationErrors.joinToString()}",
            )
        }

        return sampleUser
    }
}
