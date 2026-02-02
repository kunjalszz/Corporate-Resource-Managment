package com.example.CorporateResourceManagement.Entities;


import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Request {
	@Id
	@GeneratedValue(generator = "UUID")
	@GenericGenerator(name="UUID",strategy = "org.hibernate.id.UUIDGenerator")
	private UUID requestId;
	
	@NotBlank
	private String comments;
	@NotNull
	private LocalDateTime startTime;
	@NotNull
	private LocalDateTime endTime;
	private LocalDateTime requestAt;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@NotNull
	@JoinColumn(name="Resource_id")
	private Resource resource;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@NotNull
	@JoinColumn(name="corporate_user_id")
	private CorporateUser corporateUser;
	
	@Enumerated(EnumType.STRING)
	private Status status=Status.PENDING_MANAGER;
	
	
	public Request(UUID requestId, String comments, LocalDateTime startTime, LocalDateTime endTime,
			LocalDateTime requestAt, @NotNull Resource resource, @NotNull CorporateUser corporateUser, Status status) {
		super();
		this.requestId = requestId;
		this.comments = comments;
		this.startTime = startTime;
		this.endTime = endTime;
		this.requestAt = requestAt;
		this.resource = resource;
		this.corporateUser = corporateUser;
		this.status = status;
	}


	public Request() {
		super();
	}


	@Override
	public String toString() {
		return "Request [requestId=" + requestId + ", comments=" + comments + ", startTime=" + startTime + ", endTime="
				+ endTime + ", requestAt=" + requestAt + ", resource=" + resource + ", corporateUser=" + corporateUser
				+ ", status=" + status + "]";
	}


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


	public Resource getResource() {
		return resource;
	}


	public void setResource(Resource resource) {
		this.resource = resource;
	}


	public CorporateUser getCorporateUser() {
		return corporateUser;
	}


	public void setCorporateUser(CorporateUser corporateUser) {
		this.corporateUser = corporateUser;
	}


	public Status getStatus() {
		return status;
	}


	public void setStatus(Status status) {
		this.status = status;
	}


	

	
}

