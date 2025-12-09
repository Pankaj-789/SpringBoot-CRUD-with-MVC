package com.pankaj.demo.SpringDemo.exceptions

import com.pankaj.demo.SpringDemo.advices.ApiException
import org.springframework.http.HttpStatus

//* Custom exception class used when a requested resource
//* such as Employee, User, or any other entity is not found.

//for missing data
// Message that we want to show when exception occurs
class ResourceNotFoundException(message: String, details: Any? = null) :
    ApiException(HttpStatus.NOT_FOUND, message, details)

