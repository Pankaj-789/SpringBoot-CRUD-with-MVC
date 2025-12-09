package com.pankaj.demo.SpringDemo.annotations

import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext

class AlphabetOnlyValidator : ConstraintValidator<AlphabetOnlyValidation, String> {
    override fun isValid(value: String?, context: ConstraintValidatorContext?): Boolean {
        if(value == null) return false
        return value.matches(Regex("^[A-Za-z ]+\$"))

    }
}