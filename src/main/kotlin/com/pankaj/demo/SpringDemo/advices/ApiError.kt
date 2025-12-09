package com.pankaj.demo.SpringDemo.advices

import java.sql.Timestamp

data class ApiError(
    val timestamp: String, // When the error occurred
    val status : Int,   // HTTP status code
    val error : String,  // Short error message (ex: BAD_REQUEST)
    val message : Any?,  // Detailed error message (ex: "Employee not found")
    val path : String   // The API path where error occurred
)
