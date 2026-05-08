package com.egsys.crud.repository

import com.egsys.crud.entity.Category
import org.springframework.data.jpa.repository.JpaRepository

interface CategoryRepository : JpaRepository<Category, Long> {
	fun findAllByOrderByIdAsc(): List<Category>
}
