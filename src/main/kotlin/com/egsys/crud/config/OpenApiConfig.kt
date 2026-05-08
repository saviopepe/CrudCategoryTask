package com.egsys.crud.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {

	@Bean
	fun crudEgsysOpenAPI(): OpenAPI = OpenAPI()
		.info(
			Info()
				.title("CrudEGSYS API")
				.description("CRUD de categorias e tarefas.")
				.version("1.0.0"),
		)
}
