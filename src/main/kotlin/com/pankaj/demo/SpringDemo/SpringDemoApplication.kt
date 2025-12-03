package com.pankaj.demo.SpringDemo

import com.pankaj.demo.SpringDemo.impl.EmailNotificationService
import com.pankaj.demo.SpringDemo.impl. GPayPaymentService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SpringDemoApplication(
    private val notificationService: NotificationService,
    
    @Qualifier("gpay")
    private val paymentService: PaymentService,
    private val notificationServiceMap: Map<String, NotificationService>
) : CommandLineRunner {


    override fun run(vararg args: String) {
        println(notificationService.send("Hello"))

//        The key = bean name --> "emailNotificationService"
//        The value(service) = implementation object --> EmailNotificationService()
        notificationServiceMap.forEach { (beanName, service) ->
            println("[$beanName) -> ${service.send("Hello From Pankaj")}")

        }
        paymentService.pay("Pay")


    }
}

fun main(args: Array<String>) {
    runApplication<SpringDemoApplication>(*args)
}
