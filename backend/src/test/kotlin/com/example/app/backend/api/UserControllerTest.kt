package com.example.app.backend.api

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.asyncDispatch
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class UserControllerTest(
    @Autowired private val mockMvc: MockMvc,
) {

    @Test
    fun `sample user endpoint returns shared dto payload`() {
        val asyncResult = mockMvc.perform(get("/api/users/sample"))
            .andExpect(request().asyncStarted())
            .andReturn()

        mockMvc.perform(asyncDispatch(asyncResult))
            .andExpect(status().isOk)
            .andExpect(content().contentTypeCompatibleWith("application/json"))
            .andExpect(jsonPath("$.id").value("user-001"))
            .andExpect(jsonPath("$.displayName").value("App Template"))
            .andExpect(jsonPath("$.email").value("hello@example.com"))
            .andExpect(jsonPath("$.level").value(7))
    }
}
