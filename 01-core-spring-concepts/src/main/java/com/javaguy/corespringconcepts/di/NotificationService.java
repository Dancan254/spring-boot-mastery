package com.javaguy.corespringconcepts.di;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Notification Service - Demonstrates SETTER INJECTION
 *
 * WHEN to use Setter Injection:
 * ✅ Optional dependencies (not required for object to function)
 * ✅ Dependencies that might change at runtime (rare)
 * ✅ Avoiding circular dependencies (though design should be fixed)
 *
 * WHY NOT for required dependencies:
 * ❌ Dependencies can be null
 * ❌ Object can be created in invalid state
 * ❌ Not immutable
 */
@Service
@Slf4j
public class NotificationService {
    private SmsService smsService;
    private PushNotificationService pushNotificationService;

    public NotificationService(){
        log.info("NotificationService instance created using setter injection");
    }

    @Autowired(required = false)
    public void setSmsService(SmsService smsService) {
        log.info("SmsService set using setter injection");
        this.smsService = smsService;
    }
    @Autowired(required = false)
    public void setPushNotificationService(PushNotificationService pushNotificationService) {
        log.info("PushNotificationService set using setter injection");
        this.pushNotificationService = pushNotificationService;
    }

    public void sendNotification(String userId, String message){
        log.info("Sending notification to {} with message {}", userId, message);

        if(smsService != null){
            smsService.sendSms(userId, message);
        } else{
            log.warn("SMS Service is null, skipping SMS notification");
        }
        if(pushNotificationService != null){
            pushNotificationService.sendPushNotification(userId, message);
        } else{
            log.warn("Push Notification Service is null, skipping Push Notification");
        }
    }
}
@Service
@Slf4j
class SmsService{
    public void sendSms(String userId, String message){
       log.info("Sending SMS to {} with message {}", userId, message);
    }
}

@Service
@Slf4j
class PushNotificationService{
    public void sendPushNotification(String userId, String message){
        log.info("Sending Push Notification to {} with message {}", userId, message);
    }
}