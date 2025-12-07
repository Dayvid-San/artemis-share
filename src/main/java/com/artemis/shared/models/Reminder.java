package com.artemis.shared.models;

import java.time.LocalDateTime;

public record Reminder(String noteId, String filePath, LocalDateTime lastModified) {}