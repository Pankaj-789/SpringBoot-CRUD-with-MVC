package com.pankaj.demo.SpringDemo.annotations

import jakarta.validation.Constraint
import jakarta.validation.Payload
import kotlin.reflect.KClass

@Target(AnnotationTarget.FIELD)
@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [AlphabetOnlyValidator::class])
annotation class AlphabetOnlyValidation (
    val message : String = "Only Alphabets are allowed",
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<out Payload>> = []
)