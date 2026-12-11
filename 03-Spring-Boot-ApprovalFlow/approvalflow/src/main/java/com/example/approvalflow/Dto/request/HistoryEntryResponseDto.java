package com.example.approvalflow.Dto.request;

import com.example.approvalflow.enums.RequestStatus;
import java.time.Instant;

public record HistoryEntryResponseDto(
        String action,
        RequestStatus fromStatus,
        RequestStatus toStatus,
        RequestActorDto performedBy,
        String remarks,
        Instant at) {
}
