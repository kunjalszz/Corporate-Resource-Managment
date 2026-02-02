package com.example.CorporateResourceManagement.DTOs;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RequestRequestDTO {
	@Size(max = 500)
	@NotBlank
    private String comments;

    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @NotNull
    private UUID resourceId;
    @NotNull
    private UUID corporateUserId;

    public RequestRequestDTO(@Size(max = 500) String comments, @NotNull LocalDateTime startTime,
			@NotNull LocalDateTime endTime, @NotNull UUID resourceId, @NotNull UUID corporateUserId) {
		super();
		this.comments = comments;
		this.startTime = startTime;
		this.endTime = endTime;
		this.resourceId = resourceId;
		this.corporateUserId = corporateUserId;
	}

	public RequestRequestDTO() {
		super();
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

	


}
