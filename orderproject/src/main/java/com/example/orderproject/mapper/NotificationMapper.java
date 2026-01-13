package com.example.orderproject.mapper;

import com.example.orderproject.dto.NotificationDTO;
import com.example.orderproject.model.Notification;

public class NotificationMapper {
    public NotificationMapper() {
    }

    public static NotificationDTO notificationToDTO(Notification notification){
        return new NotificationDTO(notification.getMessage(),
                notification.getOrderId(),
                notification.getCreationTime());
    }
}
