package com.noteplan.domain;

import com.noteplan.config.exceptions.domain.BusinessException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.Objects;

public class Notes {

    private final UUID id;
    private String title;
    private String text;

    private List<String> images;

    private final UUID userId;

    public Notes(UUID id, String title, String text, List<String> images, UUID userId) {
        if (Objects.isNull(title) || title.trim().isEmpty()) {
            throw new IllegalArgumentException("O título da nota não pode ser vazio.");
        }
        this.id = id;
        this.title = title;
        this.text = text;
        this.images = Objects.requireNonNullElseGet(images, ArrayList::new);
        this.userId = userId;
    }

    public Notes(String title, String text, UUID userId) {
        this(UUID.randomUUID(), title, text, new ArrayList<>(), userId);
    }

    public void updateContent(String newTitle, String newText) {
        if (Objects.isNull(newTitle) || newTitle.trim().isEmpty()) {
            throw new BusinessException("O título da nota não pode ser vazio.");
        }
        this.title = newTitle;
        this.text = newText;
    }

    public void addImage(String imageUrl) {
        if (Objects.nonNull(imageUrl) && !imageUrl.trim().isEmpty()) {
            this.images.add(imageUrl);
        }
    }

    public boolean removeImage(String imageUrl) {
        return this.images.remove(imageUrl);
    }


    public UUID id() {
        return id;
    }

    public String title() {
        return title;
    }

    public String text() {
        return text;
    }

    public List<String> images() {
        return Collections.unmodifiableList(images);
    }

    public UUID userId() {
        return userId;
    }
}