package com.pankaj.demo.SpringDemo.advices

import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.LocalDateTime


@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationExceptions(ex: MethodArgumentNotValidException, request: HttpServletRequest):  ResponseEntity<ApiError>  {
        val errors = ex.bindingResult.fieldErrors.associate { it.field to (it.defaultMessage ?: "Invalid value") }
        val apiError = ApiError(
            timestamp = LocalDateTime.now().toString(),
            status = HttpStatus.BAD_REQUEST.value(),
            error = HttpStatus.BAD_REQUEST.reasonPhrase,
            message = errors,                  // sending map of errors
            path = request.requestURI
        )
        return ResponseEntity(apiError, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(ApiException::class)
    fun handleApiException(exception: ApiException,request : HttpServletRequest) : ResponseEntity<ApiError>{
        val apiError = ApiError(
            timestamp = LocalDateTime.now().toString(),
            status = exception.httpStatus.value(),
            error = exception.httpStatus.reasonPhrase,
            message = exception.details ?: exception.message,               // Map OR String
            path = request.requestURI
        )
        return ResponseEntity(apiError,exception.httpStatus)

    }


}
