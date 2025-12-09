package com.pankaj.demo.SpringDemo.controllers

import com.pankaj.demo.SpringDemo.dto.EmployeeRequest
import com.pankaj.demo.SpringDemo.dto.EmployeeResponse
import com.pankaj.demo.SpringDemo.entities.EmployeeEntity
import com.pankaj.demo.SpringDemo.services.EmployeeService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/employees")
class EmployeeController(private val employeeService : EmployeeService) {


    @PostMapping
    fun createEmployee(@Valid @RequestBody request: EmployeeRequest) : ResponseEntity<EmployeeResponse>{
        val savedEmployee = employeeService.createEmployee(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee)


    }

    @GetMapping
    fun getAllEmployee() : ResponseEntity<List<EmployeeResponse>>{
        val allEmployee = employeeService.getAllEmployees()
        return ResponseEntity.ok(allEmployee)
    }

    @GetMapping("/{id}")
    fun getEmployeeById(@PathVariable id : Long) : ResponseEntity<EmployeeResponse>{
        val employee = employeeService.getEmployeeById(id)
        return ResponseEntity.ok(employee)

    }


    @DeleteMapping("/{id}")
    fun deleteEmployee(@PathVariable id : Long) : ResponseEntity<Void>{
        employeeService.deleteEmployee(id)
        return ResponseEntity.noContent().build()  // 204 No Content

    }

    @PutMapping("/{id}")
    fun updateEmployeeById(@PathVariable id : Long, @RequestBody request: EmployeeRequest) : ResponseEntity<EmployeeResponse>{
        val response = employeeService.updateEmployeeById(id, request)
        return ResponseEntity.ok(response)
    }

    @PatchMapping("/{id}")
    fun updatePartialEmployeeById(@PathVariable id : Long,@RequestBody request: EmployeeRequest) : ResponseEntity<EmployeeResponse>{
        val response = employeeService.updatePartialEmployeeById(id,request)
        return ResponseEntity.ok(response)
    }


}