package com.example.CorporateResourceManagement.DTOs;

import java.time.LocalDateTime;
import java.util.UUID;

import com.example.CorporateResourceManagement.Entities.FeedbackType;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

public class FeedbackRequestDTO {
	@NotNull(message = "Comments cannot be null")
    @Size(min = 3, message = "Comments must be at least 3 characters long")
    private String comments;

    
    @NotNull(message = "Request ID is required")
    private UUID requestId;

    @NotNull(message = "Feedback type is required")
    private FeedbackType feedbackType;
    
    @NotNull(message = "GivenTo user ID is required")
    private UUID givenToId;

    public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	

	public UUID getRequestId() {
		return requestId;
	}

	public void setRequestId(UUID requestId) {
		this.requestId = requestId;
	}

	public FeedbackType getFeedbackType() {
		return feedbackType;
	}

	public void setFeedbackType(FeedbackType feedbackType) {
		this.feedbackType = feedbackType;
	}

	public UUID getGivenToId() {
		return givenToId;
	}

	public void setGivenToId(UUID givenToId) {
		this.givenToId = givenToId;
	}

	

    public FeedbackRequestDTO() {
		super();
	}

	public FeedbackRequestDTO(
			@NotNull(message = "Comments cannot be null") @Size(min = 3, message = "Comments must be at least 3 characters long") String comments,
			@NotNull(message = "Request ID is required") UUID requestId,
			@NotNull(message = "Feedback type is required") FeedbackType feedbackType,
			@NotNull(message = "GivenTo user ID is required") UUID givenToId) {
		super();
		this.comments = comments;

		this.requestId = requestId;
		this.feedbackType = feedbackType;
		this.givenToId = givenToId;
	}

	

}
