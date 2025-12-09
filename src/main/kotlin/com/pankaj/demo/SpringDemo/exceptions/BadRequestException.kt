package com.pankaj.demo.SpringDemo.exceptions

import com.pankaj.demo.SpringDemo.advices.ApiException
import org.springframework.http.HttpStatus



//for invalid user input

class BadRequestException(message : String, details : Any? = null ): ApiException(HttpStatus.BAD_REQUEST, message , details) {
}