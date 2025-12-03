package com.pankaj.demo.SpringDemo.impl

import com.pankaj.demo.SpringDemo.NotificationService
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.context.annotation.Primary
import org.springframework.stereotype.Component

@Component
@Primary
//Using it for Multiple Implementations
@ConditionalOnProperty(name = ["notification.type"],havingValue = "email")
//Now NO NEED for @Primary or @Qualifier
//Spring will automatically load the correct implementation
//Switch behavior just by modifying application.properties

class EmailNotificationService : NotificationService {

    override fun send(message: String): String {
        return "Sending notification via email..."
    }
}