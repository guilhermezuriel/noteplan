package com.noteplan.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Achievements {

    private final UUID id;
    private String title;
    private String description;
    private boolean conquered;
    private final UUID userId;
    private final LocalDateTime created;

    public Achievements(UUID id, String title, String description, boolean conquered, UUID userId, LocalDateTime created) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.conquered = conquered;
        this.userId = userId;
        this.created = created;
    }

    public Achievements(String title, String description, UUID userId) {
        this(UUID.randomUUID(), title, description, false, userId, LocalDateTime.now());
    }

    public boolean conquer() {
        if (this.conquered) {
            return false;
        }
        this.conquered = true;
        return true;
    }

    public UUID id() {
        return id;
    }

    public String title() {
        return title;
    }

    public void updateTitle(String title) {
        this.title = title;
    }

    public void updateDescription(String newDescription) {
        this.description = newDescription;
    }

    public String description() {
        return description;
    }

    public boolean hasConquered() {
        return conquered;
    }

    public UUID userId() {
        return userId;
    }

    public LocalDateTime created() {
        return created;
    }

    @Override
    public String toString() {
        return "Achievements{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", conquered=" + conquered +
                ", userId=" + userId +
                ", created=" + created +
                '}';
    }
}