package ru.sergey_white.observerexample.event;


import java.time.LocalDateTime;

public record AddUserEvent(LocalDateTime timestamp, String name, String email) {

}
