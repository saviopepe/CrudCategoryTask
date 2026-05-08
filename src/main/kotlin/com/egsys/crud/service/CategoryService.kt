package com.egsys.crud.service

import com.egsys.crud.dto.CategoryResponse
import com.egsys.crud.dto.CreateCategoryRequest
import com.egsys.crud.dto.UpdateCategoryRequest
import com.egsys.crud.dto.toResponse
import com.egsys.crud.entity.Category
import com.egsys.crud.repository.CategoryRepository
import com.egsys.crud.repository.TaskRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

@Service
class CategoryService(
	private val categoryRepository: CategoryRepository,
	private val taskRepository: TaskRepository,
) {

	@Transactional(readOnly = true)
	fun findAllOrdered(): List<CategoryResponse> =
		categoryRepository.findAllByOrderByIdAsc().map { it.toResponse() }

	@Transactional(readOnly = true)
	fun findById(id: Long): CategoryResponse =
		categoryRepository.findById(id).orElseThrow { notFound(id) }.toResponse()

	@Transactional
	fun create(request: CreateCategoryRequest): CategoryResponse {
		val category = Category(descricao = request.descricao.trim())
		return categoryRepository.save(category).toResponse()
	}

	@Transactional
	fun update(id: Long, request: UpdateCategoryRequest): CategoryResponse {
		val category = categoryRepository.findById(id).orElseThrow { notFound(id) }
		category.descricao = request.descricao.trim()
		return categoryRepository.save(category).toResponse()
	}

	@Transactional
	fun delete(id: Long) {
		if (!categoryRepository.existsById(id)) throw notFound(id)
		if (taskRepository.existsByCategoryId(id)) {
			throw ResponseStatusException(
				HttpStatus.CONFLICT,
				"Categoria $id possui tarefas associadas e não pode ser excluída.",
			)
		}
		categoryRepository.deleteById(id)
	}

	private fun notFound(id: Long) =
		ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria não encontrada: $id")
}
