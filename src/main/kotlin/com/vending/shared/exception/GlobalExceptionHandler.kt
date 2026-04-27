package com.vending.shared.exception

import jakarta.servlet.http.HttpServletRequest
import jakarta.validation.ConstraintViolationException
import org.slf4j.LoggerFactory
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException
import org.springframework.web.servlet.resource.NoResourceFoundException

@RestControllerAdvice
class GlobalExceptionHandler {

    private val logger = LoggerFactory.getLogger(javaClass)

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleResourceNotFoundException(
        ex: ResourceNotFoundException,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        return buildErrorResponse(
            status = HttpStatus.NOT_FOUND,
            message = ex.message ?: "Resource not found",
            request = request,
            logMessage = "Resource not found",
            ex = ex,
        )
    }

    @ExceptionHandler(BadRequestException::class)
    fun handleBadRequestException(
        ex: BadRequestException,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        return buildErrorResponse(
            status = HttpStatus.BAD_REQUEST,
            message = ex.message ?: "Bad request",
            request = request,
            logMessage = "Bad request",
            ex = ex,
        )
    }

    @ExceptionHandler(BusinessRuleException::class)
    fun handleBusinessRuleException(
        ex: BusinessRuleException,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        return buildErrorResponse(
            status = HttpStatus.BAD_REQUEST,
            message = ex.message ?: "Business rule violation",
            request = request,
            logMessage = "Business rule violation",
            ex = ex,
        )
    }

    @ExceptionHandler(InsufficientStockException::class)
    fun handleInsufficientStockException(
        ex: InsufficientStockException,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        return buildErrorResponse(
            status = HttpStatus.CONFLICT,
            message = ex.message ?: "Insufficient stock",
            request = request,
            logMessage = "Insufficient stock",
            ex = ex,
        )
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(
        ex: MethodArgumentNotValidException,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        val fieldErrors = ex.bindingResult.fieldErrors.map {
            "${it.field}: ${it.defaultMessage ?: "Invalid value"}"
        }

        val globalErrors = ex.bindingResult.globalErrors.map {
            it.defaultMessage ?: "Invalid object: ${it.objectName}"
        }

        val details = (fieldErrors + globalErrors)
            .filter { it.isNotBlank() }
            .ifEmpty { listOf(ex.message ?: "Validation failed") }

        logger.warn(
            "{} {} -> {} | Validation failed: {}",
            request.method,
            request.requestURI,
            HttpStatus.BAD_REQUEST.value(),
            details.joinToString("; "),
        )

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(
                ErrorResponse(
                    status = HttpStatus.BAD_REQUEST.value(),
                    error = HttpStatus.BAD_REQUEST.reasonPhrase,
                    message = "Validation failed",
                    path = request.requestURI,
                    details = details,
                ),
            )
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleHttpMessageNotReadableException(
        ex: HttpMessageNotReadableException,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        val details = listOf(
            ex.mostSpecificCause.message ?: "Request body is missing or malformed",
        )

        logger.warn(
            "{} {} -> {} | Invalid request body: {}",
            request.method,
            request.requestURI,
            HttpStatus.BAD_REQUEST.value(),
            details.joinToString("; "),
        )

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(
                ErrorResponse(
                    status = HttpStatus.BAD_REQUEST.value(),
                    error = HttpStatus.BAD_REQUEST.reasonPhrase,
                    message = "Invalid request body",
                    path = request.requestURI,
                    details = details,
                ),
            )
    }

    @ExceptionHandler(ConstraintViolationException::class)
    fun handleConstraintViolationException(
        ex: ConstraintViolationException,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        val details = ex.constraintViolations.map {
            "${it.propertyPath}: ${it.message}"
        }

        logger.warn(
            "{} {} -> {} | Constraint violation: {}",
            request.method,
            request.requestURI,
            HttpStatus.BAD_REQUEST.value(),
            details.joinToString("; "),
        )

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(
                ErrorResponse(
                    status = HttpStatus.BAD_REQUEST.value(),
                    error = HttpStatus.BAD_REQUEST.reasonPhrase,
                    message = "Constraint violation",
                    path = request.requestURI,
                    details = details,
                ),
            )
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException::class)
    fun handleMethodArgumentTypeMismatchException(
        ex: MethodArgumentTypeMismatchException,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        val details = listOf(
            "Parameter '${ex.name}' has invalid value '${ex.value}'. Expected type: ${ex.requiredType?.simpleName}",
        )

        logger.warn(
            "{} {} -> {} | Type mismatch: {}",
            request.method,
            request.requestURI,
            HttpStatus.BAD_REQUEST.value(),
            details.joinToString("; "),
        )

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(
                ErrorResponse(
                    status = HttpStatus.BAD_REQUEST.value(),
                    error = HttpStatus.BAD_REQUEST.reasonPhrase,
                    message = "Invalid request parameter",
                    path = request.requestURI,
                    details = details,
                ),
            )
    }

    @ExceptionHandler(DataIntegrityViolationException::class)
    fun handleDataIntegrityViolationException(
        ex: DataIntegrityViolationException,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        logger.warn(
            "{} {} -> {} | Data integrity violation: {}",
            request.method,
            request.requestURI,
            HttpStatus.CONFLICT.value(),
            ex.mostSpecificCause.message,
        )

        return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(
                ErrorResponse(
                    status = HttpStatus.CONFLICT.value(),
                    error = HttpStatus.CONFLICT.reasonPhrase,
                    message = "Data integrity violation",
                    path = request.requestURI,
                    details = listOf(ex.mostSpecificCause.message ?: "Database constraint violation"),
                ),
            )
    }

    @ExceptionHandler(NoResourceFoundException::class)
    fun handleNoResourceFoundException(
        ex: NoResourceFoundException,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        logger.warn(
            "{} {} -> {} | Resource not found: {}",
            request.method,
            request.requestURI,
            HttpStatus.NOT_FOUND.value(),
            ex.message,
        )

        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(
                ErrorResponse(
                    status = HttpStatus.NOT_FOUND.value(),
                    error = HttpStatus.NOT_FOUND.reasonPhrase,
                    message = "Resource not found",
                    path = request.requestURI,
                    details = listOf(ex.message ?: "Resource not found"),
                ),
            )
    }

    @ExceptionHandler(Exception::class)
    fun handleGenericException(
        ex: Exception,
        request: HttpServletRequest,
    ): ResponseEntity<ErrorResponse> {
        logger.error(
            "{} {} -> {} | Unexpected error: {}",
            request.method,
            request.requestURI,
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            ex.message,
            ex,
        )

        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(
                ErrorResponse(
                    status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    error = HttpStatus.INTERNAL_SERVER_ERROR.reasonPhrase,
                    message = "An unexpected error occurred",
                    path = request.requestURI,
                    details = emptyList(),
                ),
            )
    }

    private fun buildErrorResponse(
        status: HttpStatus,
        message: String,
        request: HttpServletRequest,
        logMessage: String,
        ex: Exception,
    ): ResponseEntity<ErrorResponse> {
        logger.warn(
            "{} {} -> {} | {}: {}",
            request.method,
            request.requestURI,
            status.value(),
            logMessage,
            message,
        )

        return ResponseEntity
            .status(status)
            .body(
                ErrorResponse(
                    status = status.value(),
                    error = status.reasonPhrase,
                    message = message,
                    path = request.requestURI,
                    details = listOfNotNull(ex.message),
                ),
            )
    }
}