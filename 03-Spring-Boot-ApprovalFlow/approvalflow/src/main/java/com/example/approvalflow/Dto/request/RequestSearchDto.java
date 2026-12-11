package com.example.approvalflow.Dto.request;

import com.example.approvalflow.enums.RequestCategory;
import com.example.approvalflow.enums.RequestPriority;
import com.example.approvalflow.enums.RequestStatus;

/** Filters for GET /api/requests. Every field is optional. */
public record RequestSearchDto(
        RequestStatus status,
        RequestPriority priority,
        RequestCategory category,
        String createdByUserId,
        String assignedReviewerId,
        Integer page,
        Integer size) {
}
