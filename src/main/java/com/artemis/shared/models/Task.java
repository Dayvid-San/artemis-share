package com.artemis.shared.models;

import java.time.LocalDateTime;

public record Task(String taskId, String userId, String description, LocalDateTime dueDate, boolean completed) {}