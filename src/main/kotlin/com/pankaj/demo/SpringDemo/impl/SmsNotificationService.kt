package com.pankaj.demo.SpringDemo.impl

import com.pankaj.demo.SpringDemo.NotificationService
import org.springframework.stereotype.Component

@Component("sms")
class SmsNotificationService : NotificationService {
    override fun send(message: String): String {
        return "Sending notifucation via sms..."
    }
}