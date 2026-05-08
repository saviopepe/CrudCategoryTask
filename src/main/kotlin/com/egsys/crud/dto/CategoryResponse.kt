package com.egsys.crud.dto

import com.egsys.crud.entity.Category

data class CategoryResponse(
	val id: Long,
	val descricao: String,
)

fun Category.toResponse() = CategoryResponse(
	id = id ?: error("Categoria sem id persistido"),
	descricao = descricao,
)
