package com.egsys.crud.repository

import com.egsys.crud.entity.Task
import org.springframework.data.jpa.repository.JpaRepository

interface TaskRepository : JpaRepository<Task, Long> {
	fun findAllByOrderByIdAsc(): List<Task>
	fun existsByCategoryId(categoryId: Long): Boolean
}
