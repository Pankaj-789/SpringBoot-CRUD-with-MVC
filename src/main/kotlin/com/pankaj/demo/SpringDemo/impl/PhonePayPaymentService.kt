package com.pankaj.demo.SpringDemo.impl

import com.pankaj.demo.SpringDemo.PaymentService
import org.springframework.stereotype.Component

@Component
class PhonePayPaymentService : PaymentService {
    override fun pay(mode: String) {
        println("Paying through PhonePay")
    }
}