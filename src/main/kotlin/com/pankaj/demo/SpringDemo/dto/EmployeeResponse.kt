package com.pankaj.demo.SpringDemo.dto

import java.time.LocalDate

/**
 * DTO used to send clean and safe data TO client.
 * We do not return JPA entity directly (security + clean API design).
 */

data class EmployeeResponse(
    val id : Long,
    val name : String,
    val email : String,
    val age : Int,
    val dateOfJoining : LocalDate,
    val isActive : Boolean
)