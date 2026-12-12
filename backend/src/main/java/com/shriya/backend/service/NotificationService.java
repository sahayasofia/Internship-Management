package com.shriya.backend.service;

import com.shriya.backend.security.AuthUser;
import com.shriya.backend.security.CurrentUser;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.shriya.backend.dto.NotificationRequest;
import com.shriya.backend.entity.Notification;
import com.shriya.backend.entity.StudentProfile;
import com.shriya.backend.repository.NotificationRepository;
import com.shriya.backend.repository.StudentProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final StudentProfileRepository studentProfileRepository;

    public Notification create(NotificationRequest request) {

        StudentProfile student = studentProfileRepository.findById(
                request.getStudentId())
                .orElseThrow();

        Notification notification = Notification.builder()
                .student(student)
                .title(request.getTitle())
                .message(request.getMessage())
                .type(request.getType())
                .isRead(false)
                .createdAt(LocalDateTime.now())
                .build();

        return notificationRepository.save(notification);

    }

    public List<Notification> getUserNotifications(Long userId) {

    // Users without a student profile (e.g. admins) simply have no notifications
    return studentProfileRepository
            .findByUserId(userId)
            .map(student -> notificationRepository
                    .findByStudentIdOrderByCreatedAtDesc(student.getId()))
            .orElse(List.of());

}

    public long unreadCount(Long userId) {

    return studentProfileRepository
            .findByUserId(userId)
            .map(student -> notificationRepository
                    .countByStudentIdAndIsReadFalse(student.getId()))
            .orElse(0L);

}

public void markAsRead(Long notificationId) {

    Notification notification = notificationRepository
            .findById(notificationId)
            .orElseThrow(() -> new RuntimeException("Notification not found"));

    // Students may only mark their own notifications as read
    AuthUser current = CurrentUser.get();
    if (current != null && !current.isAdmin()) {
        StudentProfile owner = notification.getStudent();
        if (owner == null || owner.getUser() == null
                || !current.id().equals(owner.getUser().getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "You can only update your own notifications");
        }
    }

    notification.setRead(true);

    notificationRepository.save(notification);

}

}