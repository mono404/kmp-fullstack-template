package com.example.app.shared.user

import io.konform.validation.Invalid
import io.konform.validation.Valid
import io.konform.validation.Validation
import io.konform.validation.constraints.maxLength
import io.konform.validation.constraints.maximum
import io.konform.validation.constraints.minimum
import io.konform.validation.constraints.minLength
import io.konform.validation.constraints.pattern
import kotlinx.serialization.Serializable

@Serializable
data class UserDTO(
    val id: String,
    val displayName: String,
    val email: String,
    val bio: String,
    val level: Int,
)

private val userDTOValidation = Validation<UserDTO> {
    UserDTO::id {
        minLength(3)
        maxLength(64)
    }

    UserDTO::displayName {
        minLength(2)
        maxLength(40)
    }

    UserDTO::email {
        pattern(".+@.+\\..+") hint "must be a valid email"
    }

    UserDTO::bio {
        minLength(10)
        maxLength(200)
    }

    UserDTO::level {
        minimum(1)
        maximum(99)
    }
}

fun UserDTO.validationMessages(): List<String> {
    val validationResult = userDTOValidation(this)

    return when (validationResult) {
        is Valid -> emptyList()
        is Invalid -> validationResult.errors.map { error ->
            val path = error.dataPath.takeIf { it.isNotEmpty() } ?: "root"
            "$path ${error.message}"
        }
    }
}
