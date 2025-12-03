package com.pankaj.demo.SpringDemo.impl

import com.pankaj.demo.SpringDemo.dto.EmployeeRequest
import com.pankaj.demo.SpringDemo.dto.EmployeeResponse
import com.pankaj.demo.SpringDemo.entities.EmployeeEntity
import com.pankaj.demo.SpringDemo.repositories.EmployeeRepository
import com.pankaj.demo.SpringDemo.services.EmployeeService
import com.pankaj.demo.SpringDemo.utils.toEntity
import com.pankaj.demo.SpringDemo.utils.toResponse
import org.springframework.stereotype.Service

/**
 * Business logic goes here.
 * Controller should NOT contain logic.
 */

@Service
class EmployeeServiceImpl(private val employeeRepository: EmployeeRepository) : EmployeeService {

    override fun createEmployee(request: EmployeeRequest): EmployeeResponse {
        // Convert RequestDTO → Entity
        val entity = EmployeeEntity(
            name = request.name,
            email = request.email,
            age = request.age,
            dateOfJoining = request.dateOfJoining,
            isActive = request.isActive
        )

        val saved = employeeRepository.save(entity)  // Save entity to DB and get saved entity (with ID)


        return saved.toResponse()   // Convert entity → ResponseDTO

    }

    /**
     * Fetch a single employee by ID.
     * If not found → throw an exception.
     */
    override fun getEmployeeById(id: Long): EmployeeResponse {

        // findById() returns Optional → we check if present

        val employee = employeeRepository.findById(id).orElseThrow {
            RuntimeException("Employee not found for id : $id")
        }
        return employee.toResponse()  // Convert entity → response DTO


    }

    /**
     * Get all employees
     */
    override fun getAllEmployees(): List<EmployeeResponse> {
        val list = employeeRepository.findAll()
        println("Employees in DB: $list")
        return list.map { it.toResponse() }

    }

    override fun updateEmployeeById(id: Long, request: EmployeeRequest): EmployeeResponse {
        val existing = employeeRepository.findById(id).orElseThrow{
            RuntimeException("Employee not find for id : $id")
        }
        // Convert request → entity but keep original ID
        val updateEntity = request.toEntity().copy(id = existing.id)
        val saved = employeeRepository.save(updateEntity)
        return saved.toResponse()

    }

//    Controller → Service → Repository → DB delete
//    Controller → returns 204 No Content
    override fun deleteEmployee(id: Long) {
        employeeRepository.deleteById(id)

    }

    override fun updatePartialEmployeeById(id: Long, request: EmployeeRequest): EmployeeResponse {
        val employee = employeeRepository.findById(id).orElseThrow{
            RuntimeException("Employee not find for id : $id")

        }
//        Update only non-null fields
        request.name.let { employee.name = it }
        request.email.let { employee.email = it }
        request.age.let { employee.age = it }
        request.dateOfJoining.let { employee.dateOfJoining = it }
        request.isActive.let { employee.isActive = it }

        val updated = employeeRepository.save(employee)
        return updated.toResponse()

    }
}