package com.pankaj.demo.SpringDemo.exceptions

import com.pankaj.demo.SpringDemo.advices.ApiException
import org.springframework.http.HttpStatus

//for login/auth issues

class UnauthorizedException(message : String): ApiException(HttpStatus.UNAUTHORIZED,message) {
}