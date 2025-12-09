package com.pankaj.demo.SpringDemo.repositories

import com.pankaj.demo.SpringDemo.entities.EmployeeEntity
import org.springframework.data.jpa.repository.JpaRepository


/**
 * Repository layer that directly talks to the database.
 * JpaRepository gives default CRUD functions (save, findById, delete, findAll)
 */
interface EmployeeRepository : JpaRepository<EmployeeEntity, Long> {

    fun existsByEmail(email : String) : Boolean


}