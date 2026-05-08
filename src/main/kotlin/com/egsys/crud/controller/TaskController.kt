package com.egsys.crud.controller

import com.egsys.crud.dto.CreateTaskRequest
import com.egsys.crud.dto.TaskResponse
import com.egsys.crud.dto.UpdateTaskRequest
import com.egsys.crud.service.TaskService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "Tarefas", description = "CRUD de tarefas (título, descrição opcional, categoria, data e hora).")
class TaskController(
	private val taskService: TaskService,
) {

	@GetMapping
	@Operation(summary = "Listar tarefas")
	fun list(): List<TaskResponse> = taskService.findAll()

	@GetMapping("/{id}")
	@Operation(summary = "Buscar tarefa por id")
	fun get(@PathVariable id: Long): TaskResponse = taskService.findById(id)

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "Criar tarefa")
	fun create(@RequestBody @Valid request: CreateTaskRequest): TaskResponse =
		taskService.create(request)

	@PutMapping("/{id}")
	@Operation(summary = "Atualizar tarefa")
	fun update(
		@PathVariable id: Long,
		@RequestBody @Valid request: UpdateTaskRequest,
	): TaskResponse = taskService.update(id, request)

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Operation(summary = "Excluir tarefa")
	fun delete(@PathVariable id: Long) {
		taskService.delete(id)
	}
}
