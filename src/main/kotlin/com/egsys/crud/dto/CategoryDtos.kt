package com.egsys.crud.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateCategoryRequest(
	@field:NotBlank
	@field:Size(max = 120)
	val descricao: String,
)

data class UpdateCategoryRequest(
	@field:NotBlank
	@field:Size(max = 120)
	val descricao: String,
)
