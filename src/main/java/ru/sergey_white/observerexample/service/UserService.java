package ru.sergey_white.observerexample.service;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import ru.sergey_white.observerexample.event.AddUserEvent;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private final ApplicationEventPublisher publisher;

    public void addUser(String name, String email) {

//     здесь логика работы с бд и т.д

        publisher.publishEvent(new AddUserEvent(LocalDateTime.now(), name, email));

    }

}
