package com.pankaj.demo.SpringDemo.services

import com.pankaj.demo.SpringDemo.dto.EmployeeRequest
import com.pankaj.demo.SpringDemo.dto.EmployeeResponse
import org.springframework.stereotype.Service

/**
 * Defines WHAT the service should do.
 * Does not contain implementation — only function names.
 */

interface EmployeeService {

    fun createEmployee(request: EmployeeRequest) : EmployeeResponse

    fun getEmployeeById(id : Long) : EmployeeResponse

    fun getAllEmployees() : List<EmployeeResponse>

    fun updateEmployeeById(id : Long, request: EmployeeRequest) : EmployeeResponse

    fun deleteEmployee(id : Long)

    fun updatePartialEmployeeById(id : Long, request: EmployeeRequest) : EmployeeResponse

}