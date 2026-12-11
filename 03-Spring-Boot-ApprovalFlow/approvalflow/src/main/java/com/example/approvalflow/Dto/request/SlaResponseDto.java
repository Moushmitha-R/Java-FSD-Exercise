package com.example.approvalflow.Dto.request;

import java.time.Instant;

public record SlaResponseDto(
        Instant dueAt,
        Boolean breached,
        Instant breachedAt) {
}
