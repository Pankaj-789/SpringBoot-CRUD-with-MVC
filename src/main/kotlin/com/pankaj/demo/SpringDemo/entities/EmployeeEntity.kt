package com.pankaj.demo.SpringDemo.entities

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDate

//(Controller → Service → Repository → DB).


//A JPA Entity is a Kotlin class that represents a database table.
//Each object = one row
//Each property = one column
@Entity
@Table(name = "employees") //explicitly set the table name (otherwise class name is used)

data class EmployeeEntity(

    @Id  // Primary key of the table
    @GeneratedValue(strategy = GenerationType.AUTO)   // Auto-generate the primary key value
    val id: Long? = null, //- Must be nullable (Long?) because ID is generated AFTER saving.

    @Column(nullable = false)
    var name: String = "",

    @Column(nullable = false, unique = true)
    var email: String = "",

    var age: Int = 0,

    var dateOfJoining: LocalDate = LocalDate.now(),

    @JsonProperty("isActive")
    var isActive: Boolean = true,


)
