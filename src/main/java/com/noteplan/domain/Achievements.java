package com.noteplan.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public record Achievements(
        UUID id,
        String title,
        String description,
        boolean conquered,
        UUID userId,
        LocalDateTime created
) {
}
