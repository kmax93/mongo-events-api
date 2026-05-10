package com.kevin.events.controller;

import com.kevin.events.document.UserEvent;
import com.kevin.events.dto.request.CreateUserEventRequest;
import com.kevin.events.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventsController {

    private final EventService eventService;

    @PostMapping
    public UserEvent save(@Valid @RequestBody CreateUserEventRequest request) {
        return eventService.save(request);
    }

    @GetMapping
    public Page<UserEvent> findAll(
        @RequestParam(defaultValue = "0") Integer page,
        @RequestParam(defaultValue = "10") Integer size
    ) {
        return eventService.findAll(page, size);
    }

    @GetMapping("/user/{userId}")
    public Page<UserEvent> findByUserId(
        @PathVariable String userId,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        return eventService.findByUserId(
            userId,
            page,
            size
        );
    }

    @DeleteMapping
    public void deleteAll() {
        eventService.deleteAll();
    }

}