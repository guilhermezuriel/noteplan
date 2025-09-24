package com.noteplan.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record Steps(
        UUID id,
        String task,
        String description,
        LocalDate maximumDate,
        boolean completed,
        LocalDateTime createdAt,
        UUID actionsId
) {
}
