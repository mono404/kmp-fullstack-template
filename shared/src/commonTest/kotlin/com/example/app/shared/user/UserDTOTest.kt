package com.example.app.shared.user

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class UserDTOTest {

    @Test
    fun `valid dto passes shared validation`() {
        val user = UserDTO(
            id = "user-123",
            displayName = "Mono User",
            email = "mono@example.com",
            bio = "공유 DTO에 붙은 Konform 검증이 통과하는 정상 샘플입니다.",
            level = 5,
        )

        assertTrue(user.validationMessages().isEmpty())
    }

    @Test
    fun `invalid dto returns readable validation messages`() {
        val user = UserDTO(
            id = "u",
            displayName = "A",
            email = "not-an-email",
            bio = "짧음",
            level = 0,
        )

        val messages = user.validationMessages()

        assertEquals(5, messages.size)
        assertTrue(messages.any { it.contains("id") })
        assertTrue(messages.any { it.contains("email") })
    }
}
