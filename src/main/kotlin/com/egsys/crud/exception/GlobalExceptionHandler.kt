package com.egsys.crud.exception

import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException
import org.springframework.web.server.ResponseStatusException

@RestControllerAdvice
class GlobalExceptionHandler {

	private val log = LoggerFactory.getLogger(javaClass)

	@ExceptionHandler(MethodArgumentNotValidException::class)
	fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<ApiError> {
		val fieldErrors = ex.bindingResult.fieldErrors.map {
			FieldErrorMessage(
				field = it.field,
				message = it.defaultMessage ?: "valor inválido",
			)
		}
		return badRequest("Erro de validação", fieldErrors)
	}

	@ExceptionHandler(HttpMessageNotReadableException::class)
	fun handleNotReadable(ex: HttpMessageNotReadableException): ResponseEntity<ApiError> =
		badRequest("Corpo da requisição inválido ou mal formado")

	@ExceptionHandler(MethodArgumentTypeMismatchException::class)
	fun handleTypeMismatch(ex: MethodArgumentTypeMismatchException): ResponseEntity<ApiError> =
		badRequest("Parâmetro '${ex.name}' com valor inválido")

	@ExceptionHandler(ResponseStatusException::class)
	fun handleResponseStatus(ex: ResponseStatusException): ResponseEntity<ApiError> {
		val status = HttpStatus.valueOf(ex.statusCode.value())
		val body = ApiError(
			status = status.value(),
			error = status.reasonPhrase,
			message = ex.reason ?: status.reasonPhrase,
		)
		return ResponseEntity.status(status).body(body)
	}

	@ExceptionHandler(Exception::class)
	fun handleGeneric(ex: Exception): ResponseEntity<ApiError> {
		log.error("Erro inesperado", ex)
		val status = HttpStatus.INTERNAL_SERVER_ERROR
		val body = ApiError(
			status = status.value(),
			error = status.reasonPhrase,
			message = "Erro inesperado",
		)
		return ResponseEntity.status(status).body(body)
	}

	private fun badRequest(
		message: String,
		fieldErrors: List<FieldErrorMessage>? = null,
	): ResponseEntity<ApiError> {
		val status = HttpStatus.BAD_REQUEST
		val body = ApiError(
			status = status.value(),
			error = status.reasonPhrase,
			message = message,
			fieldErrors = fieldErrors,
		)
		return ResponseEntity.status(status).body(body)
	}
}
