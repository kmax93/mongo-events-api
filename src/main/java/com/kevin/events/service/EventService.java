package com.kevin.events.service;

import com.kevin.events.document.UserEvent;
import com.kevin.events.dto.request.CreateUserEventRequest;
import com.kevin.events.repository.UserEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class EventService {

    private final UserEventRepository userEventRepository;

    public UserEvent save(CreateUserEventRequest request) {

        log.info("Creating user event for userId={}", request.getUserId());

        return userEventRepository.save(
            UserEvent.builder()
                .userId(request.getUserId())
                .eventType(request.getEventType())
                .metadata(request.getMetadata())
            .build()
        );
    }

    public Page<UserEvent> findAll(int page, int size) {
        return userEventRepository.findAll(PageRequest.of(page, size));
    }

    public Page<UserEvent> findByUserId(String userId, int page, int size) {
        return userEventRepository.findByUserId(userId, PageRequest.of(page, size));
    }

    public void deleteAll() {
        userEventRepository.deleteAll();
    }

}