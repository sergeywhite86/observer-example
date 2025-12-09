package ru.sergey_white.observerexample.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import ru.sergey_white.observerexample.event.AddUserEvent;

@Service
@Slf4j
public class TimeRegisterService {

    @EventListener
    public void addUserHandler(AddUserEvent event) {
        log.info("TimeRegisterService received AddUserEvent {}", event);
    }

}
