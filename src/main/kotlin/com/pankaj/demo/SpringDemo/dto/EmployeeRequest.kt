package com.pankaj.demo.SpringDemo.dto

import com.pankaj.demo.SpringDemo.annotations.AlphabetOnlyValidation
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import java.time.LocalDate

/**
 * DTO used when client sends JSON to API
 * We NEVER expose Entity directly in Controller
 */

data class EmployeeRequest(

    @field:AlphabetOnlyValidation // custom annotation banaya
    @field:NotBlank("Name should not be blank")
    val name : String,

    @field:Email("Email should be in proper format")
    val email : String,

    val age : Int,

    val dateOfJoining : LocalDate,

    val isActive : Boolean,
 
)