package com.egsys.crud.dto

import com.egsys.crud.entity.Task
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import java.time.LocalDateTime

data class TaskResponse(
	val id: Long,
	val titulo: String,
	val descricao: String?,
	val categoria: CategoryResponse,
	val dataHora: LocalDateTime,
)

data class CreateTaskRequest(
	@field:NotBlank
	@field:Size(max = 200)
	val titulo: String,
	@field:Size(max = 2000)
	val descricao: String? = null,
	@field:NotNull
	val categoriaId: Long?,
	@field:NotNull
	val dataHora: LocalDateTime?,
)

data class UpdateTaskRequest(
	@field:NotBlank
	@field:Size(max = 200)
	val titulo: String,
	@field:Size(max = 2000)
	val descricao: String? = null,
	@field:NotNull
	val categoriaId: Long?,
	@field:NotNull
	val dataHora: LocalDateTime?,
)

fun Task.toResponse() = TaskResponse(
	id = id ?: error("Tarefa sem id persistido"),
	titulo = titulo,
	descricao = descricao,
	categoria = category.toResponse(),
	dataHora = dataHora,
)
