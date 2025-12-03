package com.pankaj.demo.SpringDemo.impl

import com.pankaj.demo.SpringDemo.PaymentService
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Component

@Component("gpay")
//@Qualifier("gpay")
//You should NOT put @Qualifier on the implementation class.
//✔ @Qualifier belongs only at the injection point, not on the bean class.
class GPayPaymentService : PaymentService {
    override fun pay(mode: String) {
        println("Paying through GPay")

    }
}