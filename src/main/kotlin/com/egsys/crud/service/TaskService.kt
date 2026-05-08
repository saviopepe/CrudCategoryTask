package com.egsys.crud.service

import com.egsys.crud.dto.CreateTaskRequest
import com.egsys.crud.dto.TaskResponse
import com.egsys.crud.dto.UpdateTaskRequest
import com.egsys.crud.dto.toResponse
import com.egsys.crud.entity.Task
import com.egsys.crud.repository.CategoryRepository
import com.egsys.crud.repository.TaskRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

@Service
class TaskService(
	private val taskRepository: TaskRepository,
	private val categoryRepository: CategoryRepository,
) {

	@Transactional(readOnly = true)
	fun findAll(): List<TaskResponse> =
		taskRepository.findAllByOrderByIdAsc().map { it.toResponse() }

	@Transactional(readOnly = true)
	fun findById(id: Long): TaskResponse {
		val task = taskRepository.findById(id).orElseThrow { notFound(id) }
		return task.toResponse()
	}

	@Transactional
	fun create(request: CreateTaskRequest): TaskResponse {
		val category = categoryRepository.findById(request.categoriaId!!)
			.orElseThrow { badCategory(request.categoriaId) }
		val task = Task(
			titulo = request.titulo,
			descricao = request.descricao,
			category = category,
			dataHora = request.dataHora!!,
		)
		return taskRepository.save(task).toResponse()
	}

	@Transactional
	fun update(id: Long, request: UpdateTaskRequest): TaskResponse {
		val task = taskRepository.findById(id).orElseThrow { notFound(id) }
		val category = categoryRepository.findById(request.categoriaId!!)
			.orElseThrow { badCategory(request.categoriaId) }
		task.titulo = request.titulo
		task.descricao = request.descricao
		task.category = category
		task.dataHora = request.dataHora!!
		return taskRepository.save(task).toResponse()
	}

	@Transactional
	fun delete(id: Long) {
		if (!taskRepository.existsById(id)) throw notFound(id)
		taskRepository.deleteById(id)
	}

	private fun notFound(id: Long) =
		ResponseStatusException(HttpStatus.NOT_FOUND, "Tarefa não encontrada: $id")

	private fun badCategory(id: Long) =
		ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria inválida: $id")
}
