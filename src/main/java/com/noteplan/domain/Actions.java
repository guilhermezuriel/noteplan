package com.noteplan.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public record Actions(
        UUID id,
        String name,
        String importance,
        boolean completed,
        LocalDateTime startDate,
        LocalDateTime completionDate,
        UUID achievementId
) {
}
