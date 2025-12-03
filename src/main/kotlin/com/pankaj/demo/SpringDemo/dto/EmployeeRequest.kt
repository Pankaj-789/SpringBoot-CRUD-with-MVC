package com.pankaj.demo.SpringDemo.dto

import java.time.LocalDate

/**
 * DTO used when client sends JSON to API
 * We NEVER expose Entity directly in Controller
 */

data class EmployeeRequest(
    val name : String,
    val email : String,
    val age : Int,
    val dateOfJoining : LocalDate,
    val isActive : Boolean
)