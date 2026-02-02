package com.example.CorporateResourceManagement.DTOs;

import java.time.LocalDateTime;
import java.util.UUID;

import com.example.CorporateResourceManagement.Entities.FeedbackType;

public class FeedbackResponseDTO {
	 private UUID feedbackId;
	    private String comments;
	    private LocalDateTime feedbackAt;
	    private FeedbackType feedbackType;

	    private UUID requestId;
	    private String givenToName;
	    public FeedbackResponseDTO() {
			super();
		}
		public FeedbackResponseDTO(UUID feedbackId, String comments, LocalDateTime feedbackAt,
				FeedbackType feedbackType, UUID requestId, String givenToName, UUID givenToId) {
			super();
			this.feedbackId = feedbackId;
			this.comments = comments;
			this.feedbackAt = feedbackAt;
			this.feedbackType = feedbackType;
			this.requestId = requestId;
			this.givenToName = givenToName;
			this.givenToId = givenToId;
		}
		public UUID getFeedbackId() {
			return feedbackId;
		}
		public void setFeedbackId(UUID feedbackId) {
			this.feedbackId = feedbackId;
		}
		public String getComments() {
			return comments;
		}
		public void setComments(String comments) {
			this.comments = comments;
		}
		public LocalDateTime getFeedbackAt() {
			return feedbackAt;
		}
		public void setFeedbackAt(LocalDateTime feedbackAt) {
			this.feedbackAt = feedbackAt;
		}
		public FeedbackType getFeedbackType() {
			return feedbackType;
		}
		public void setFeedbackType(FeedbackType feedbackType) {
			this.feedbackType = feedbackType;
		}
		public UUID getRequestId() {
			return requestId;
		}
		public void setRequestId(UUID requestId) {
			this.requestId = requestId;
		}
		public String getGivenToName() {
			return givenToName;
		}
		public void setGivenToName(String givenToName) {
			this.givenToName = givenToName;
		}
		public UUID getGivenToId() {
			return givenToId;
		}
		public void setGivenToId(UUID givenToId) {
			this.givenToId = givenToId;
		}
		private UUID givenToId;

}
