package com.egsys.crud.controller

import com.egsys.crud.dto.CategoryResponse
import com.egsys.crud.dto.CreateCategoryRequest
import com.egsys.crud.dto.UpdateCategoryRequest
import com.egsys.crud.service.CategoryService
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
@RequestMapping("/api/categories")
@Tag(name = "Categorias", description = "CRUD de categorias de tarefas (id e descrição).")
class CategoryController(
	private val categoryService: CategoryService,
) {

	@GetMapping
	@Operation(summary = "Listar categorias")
	fun list(): List<CategoryResponse> = categoryService.findAllOrdered()

	@GetMapping("/{id}")
	@Operation(summary = "Buscar categoria por id")
	fun get(@PathVariable id: Long): CategoryResponse = categoryService.findById(id)

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "Criar categoria")
	fun create(@RequestBody @Valid request: CreateCategoryRequest): CategoryResponse =
		categoryService.create(request)

	@PutMapping("/{id}")
	@Operation(summary = "Atualizar categoria")
	fun update(
		@PathVariable id: Long,
		@RequestBody @Valid request: UpdateCategoryRequest,
	): CategoryResponse = categoryService.update(id, request)

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Operation(summary = "Excluir categoria (proibido se tiver tarefas associadas)")
	fun delete(@PathVariable id: Long) {
		categoryService.delete(id)
	}
}
