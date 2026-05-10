package com.kevin.events.repository;

import com.kevin.events.document.UserEvent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserEventRepository extends MongoRepository<UserEvent, String> {

    Page<UserEvent> findByUserId(String userId, Pageable pageable);

}