package com.artemis.shared.models;

import java.time.LocalDateTime;

public record VoiceCommandLog(String logId, String command, LocalDateTime timestamp) {}