package com.example.CorporateResourceManagement.DTOs;

import java.time.LocalDateTime;
import java.util.UUID;

import com.example.CorporateResourceManagement.Entities.Status;

public class RequestResponseDTO {
	
	private UUID requestId;
    private String comments;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime requestAt;
    private UUID resourceId;
    private UUID corporateUserId;
    private Status status;
	public UUID getRequestId() {
		return requestId;
	}
	public void setRequestId(UUID requestId) {
		this.requestId = requestId;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public LocalDateTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}
	public LocalDateTime getEndTime() {
		return endTime;
	}
	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}
	public LocalDateTime getRequestAt() {
		return requestAt;
	}
	public void setRequestAt(LocalDateTime requestAt) {
		this.requestAt = requestAt;
	}
	public UUID getResourceId() {
		return resourceId;
	}
	public void setResourceId(UUID resourceId) {
		this.resourceId = resourceId;
	}
	public UUID getCorporateUserId() {
		return corporateUserId;
	}
	public void setCorporateUserId(UUID corporateUserId) {
		this.corporateUserId = corporateUserId;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public RequestResponseDTO(UUID requestId, String comments, LocalDateTime startTime, LocalDateTime endTime,
			LocalDateTime requestAt, UUID resourceId, UUID corporateUserId, Status status) {
		super();
		this.requestId = requestId;
		this.comments = comments;
		this.startTime = startTime;
		this.endTime = endTime;
		this.requestAt = requestAt;
		this.resourceId = resourceId;
		this.corporateUserId = corporateUserId;
		this.status = status;
	}
	public RequestResponseDTO() {
		super();
	}


}
