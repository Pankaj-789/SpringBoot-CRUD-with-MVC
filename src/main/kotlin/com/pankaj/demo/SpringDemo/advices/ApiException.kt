package com.pankaj.demo.SpringDemo.advices

import org.springframework.http.HttpStatus

open class ApiException(
    val httpStatus: HttpStatus,
    override val message: String?,
    val details: Any? = null
) : RuntimeException(message)