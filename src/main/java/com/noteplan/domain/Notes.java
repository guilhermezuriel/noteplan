package com.noteplan.domain;

import java.util.List;
import java.util.UUID;

public record Notes(
        UUID id,
        String title,
        String text,
        List<String> images,
        UUID userId
) {
}
