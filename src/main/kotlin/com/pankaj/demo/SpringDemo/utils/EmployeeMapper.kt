package com.pankaj.demo.SpringDemo.utils

import com.pankaj.demo.SpringDemo.dto.EmployeeRequest
import com.pankaj.demo.SpringDemo.dto.EmployeeResponse
import com.pankaj.demo.SpringDemo.entities.EmployeeEntity


/**
 * Converts RequestDTO → Entity
 */

fun EmployeeRequest.toEntity() : EmployeeEntity{
    return EmployeeEntity(
        id = null, // DB will generate ID
        name = this.name,
        email = this.email,
        age = this.age,
        dateOfJoining = this.dateOfJoining,
        isActive = this.isActive
    )
}

/**
 * Converts Entity → ResponseDTO
 */

fun EmployeeEntity.toResponse() : EmployeeResponse{
    return EmployeeResponse(
        id = this.id!!,
        name = this.name,
        email = this.email,
        age = this.age,
        dateOfJoining = this.dateOfJoining,
        isActive = this.isActive

    )
}