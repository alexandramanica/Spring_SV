package com.example.orderproject.service;

import com.example.orderproject.dto.NotificationDTO;
import com.example.orderproject.mapper.NotificationMapper;
import com.example.orderproject.model.Notification;
import com.example.orderproject.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {
    private final NotificationRepository notificationRepository;

    @Autowired
    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public List<NotificationDTO> getNotification(String email){
        return notificationRepository.findByCustomerEmailOrderByCreationTimeDesc(email).stream().map(NotificationMapper::notificationToDTO).toList();
    }
}
