package com.noteplan.domain;

import com.noteplan.config.exceptions.domain.BusinessException;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Actions {

    private final UUID id;
    private String name;
    private String aNamedImportance;
    private boolean completed;
    private final UUID achievementId;

    private LocalDateTime startDate;
    private LocalDateTime completionDate;


    public Actions(UUID id, String name, String aNamedImportance, boolean completed,
                   LocalDateTime startDate, LocalDateTime completionDate, UUID achievementId) {

        if (completed && Objects.isNull(completionDate)) {
            throw new IllegalArgumentException("A Ação concluída deve ter uma data de conclusão.");
        }

        this.id = id;
        this.name = name;
        this.aNamedImportance = aNamedImportance;
        this.completed = completed;
        this.startDate = startDate;
        this.completionDate = completionDate;
        this.achievementId = achievementId;
    }


    public Actions(String name, String aNamedImportance, UUID achievementId) {

        this(UUID.randomUUID(), name, aNamedImportance, false, LocalDateTime.now(), null, achievementId);

        if (Objects.isNull(name) || name.trim().isEmpty()) {
            throw new BusinessException("O nome da Ação não pode ser vazio.");
        }
    }

    public boolean startAction(){
        if(this.startDate != null){
            return false;
        }
        this.startDate = LocalDateTime.now();
        return true;
    }


    public boolean complete() {
        if (this.completed) {
            return false;
        }
        this.completed = true;
        this.completionDate = LocalDateTime.now();
        return true;
    }

    public void reopen() {
        this.completed = false;
        this.completionDate = null;
    }

    public void updateDetails(String newName, String newImportance) {
        if (Objects.isNull(newName) || newName.trim().isEmpty()) {
            throw new BusinessException("O novo nome da Ação não pode ser vazio.");
        }
        this.name = newName;
        this.aNamedImportance = newImportance;
    }


    public UUID id() {
        return id;
    }

    public String name() {
        return name;
    }

    public String importance() {
        return aNamedImportance;
    }

    public boolean hasBeenCompleted() {
        return completed;
    }

    public LocalDateTime startDate() {
        return startDate;
    }

    public LocalDateTime completionDate() {
        return completionDate;
    }

    public UUID achievementId() {
        return achievementId;
    }
}