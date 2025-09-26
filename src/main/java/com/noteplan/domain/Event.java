package com.noteplan.domain;

import com.noteplan.config.exceptions.domain.BusinessException;
import com.noteplan.domain.enums.EventType;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Event {

    private final UUID id;
    private final UUID calendarId;

    private String title;
    private String description;
    private String location;
    private EventType type;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Event(UUID id, String title, String description, String location, EventType type,
                 LocalDateTime startTime, LocalDateTime endTime, UUID calendarId) {

        if (startTime.isAfter(endTime)) {
            throw new BusinessException("A hora de início do evento não pode ser após a hora de término.");
        }

        this.id = id;
        this.title = title;
        this.description = description;
        this.location = location;
        this.type = type;
        this.startTime = startTime;
        this.endTime = endTime;
        this.calendarId = calendarId;
    }


    public Event(String title, LocalDateTime startTime, LocalDateTime endTime, EventType type, UUID calendarId) {
        this(UUID.randomUUID(), title, null, null, type, startTime, endTime, calendarId);
        if (Objects.isNull(title) || title.trim().isEmpty()) {
            throw new BusinessException("O título do evento não pode ser vazio.");
        }
    }


    public void reschedule(LocalDateTime newStartTime, LocalDateTime newEndTime) {
        if (newStartTime.isAfter(newEndTime)) {
            throw new BusinessException("A nova hora de início deve ser antes da nova hora de término.");
        }
        this.startTime = newStartTime;
        this.endTime = newEndTime;
    }

    public void updateDetails(String newTitle, String newDescription, String newLocation, EventType newType) {
        if (Objects.isNull(newTitle) || newTitle.trim().isEmpty()) {
            throw new BusinessException("O título do evento não pode ser vazio na atualização.");
        }
        this.title = newTitle;
        this.description = newDescription;
        this.location = newLocation;
        this.type = newType;
    }


    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public EventType getType() {
        return type;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public UUID getCalendarId() {
        return calendarId;
    }
}