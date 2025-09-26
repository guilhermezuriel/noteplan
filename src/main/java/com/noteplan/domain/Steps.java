package com.noteplan.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class Steps {

    private final UUID id;
    private String task;
    private String description;
    private final LocalDate maximumDate;
    private boolean completed;
    private final LocalDateTime createdAt;
    private final UUID actionsId;

    public Steps(UUID id, String task, String description, LocalDate maximumDate, boolean completed, LocalDateTime createdAt, UUID actionsId) {
        this.id = id;
        this.task = task;
        this.description = description;
        this.maximumDate = maximumDate;
        this.completed = completed;
        this.createdAt = createdAt;
        this.actionsId = actionsId;
    }

    private Steps(String task, String description, LocalDate maximumDate, boolean completed, UUID actionsId) {
        this(UUID.randomUUID(),
                task,
                description,
                maximumDate,
                completed,
                LocalDateTime.now(),
                actionsId);
    }

    public static Steps create(String task, String description, LocalDate maximumDate, boolean completed, UUID actionsId) {
        return new Steps(task, description, maximumDate, completed, actionsId);
    }

    public void update(String task, String description) {
        this.task = task;
        this.description = description;
    }

    public void completeTask(){
        this.completed = true;
    }


    public UUID id() {
        return id;
    }

    public String task() {
        return task;
    }

    public String description() {
        return description;
    }

    public LocalDate maximumDate() {
        return maximumDate;
    }

    public boolean completed() {
        return completed;
    }

    public LocalDateTime createdAt() {
        return createdAt;
    }

    public UUID actionsId() {
        return actionsId;
    }

}