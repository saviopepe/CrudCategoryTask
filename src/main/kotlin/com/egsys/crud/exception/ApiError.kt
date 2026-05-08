package com.egsys.crud.exception

import java.time.LocalDateTime

data class ApiError(
	val status: Int,
	val error: String,
	val message: String,
	val timestamp: LocalDateTime = LocalDateTime.now(),
	val fieldErrors: List<FieldErrorMessage>? = null,
)

data class FieldErrorMessage(
	val field: String,
	val message: String,
)
