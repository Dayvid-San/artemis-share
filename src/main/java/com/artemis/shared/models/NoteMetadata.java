package com.artemis.shared.models;

import java.time.LocalDateTime;

public record NoteMetadata(String noteId, String filePath, LocalDateTime lastModified) {}