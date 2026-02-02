package com.example.CorporateResourceManagement.Entities;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Feedback {
	@Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
	private UUID feedbackId;
	
	private String comments;
	
	private LocalDateTime feedbackAt;
	
	@OneToOne
    private Request request;
	
	 @Enumerated(EnumType.STRING)
	    private FeedbackType feedbackType;
	
	    private UUID givenTo;

	 public Feedback() {
		super();
	 }

	 public Feedback(UUID feedbackId, String comments, LocalDateTime feedbackAt, Request request,
			FeedbackType feedbackType, UUID givenTo) {
		super();
		this.feedbackId = feedbackId;
		this.comments = comments;
		this.feedbackAt = feedbackAt;
		this.request = request;
		this.feedbackType = feedbackType;
		this.givenTo = givenTo;
	 }

	 @Override
	 public String toString() {
		return "Feedback [feedbackId=" + feedbackId + ", comments=" + comments + ", feedbackAt=" + feedbackAt
				+ ", request=" + request + ", givenTo=" + givenTo + "]";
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

	 public Request getRequest() {
		 return request;
	 }

	 public void setRequest(Request request) {
		 this.request = request;
	 }

	 public FeedbackType getFeedbackType() {
		 return feedbackType;
	 }

	 public void setFeedbackType(FeedbackType feedbackType) {
		 this.feedbackType = feedbackType;
	 }

	 public UUID getGivenTo() {
		 return givenTo;
	 }

	 public void setGivenTo(UUID givenTo) {
		 this.givenTo = givenTo;
	 }
	
	
	
	
	

}
