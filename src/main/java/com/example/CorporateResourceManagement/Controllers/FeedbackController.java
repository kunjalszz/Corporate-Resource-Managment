package com.example.CorporateResourceManagement.Controllers;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CorporateResourceManagement.DTOs.FeedbackRequestDTO;
import com.example.CorporateResourceManagement.DTOs.FeedbackResponseDTO;
import com.example.CorporateResourceManagement.Exceptions.FeedbackNotFoundException;
import com.example.CorporateResourceManagement.ServicesInterface.FeedbackService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/feedbacks")
@CrossOrigin(origins = "http://localhost:4200")
public class FeedbackController {
	@Autowired
	private FeedbackService feedbackService;
	
	@PostMapping
	public ResponseEntity<FeedbackResponseDTO> giveFeedback(@Valid @RequestBody FeedbackRequestDTO feedback) {
        FeedbackResponseDTO createdFeedback = feedbackService.giveFeedback(feedback);
        return ResponseEntity.status(201).body(createdFeedback);
    }
	
	 @GetMapping
	    public ResponseEntity<Page<FeedbackResponseDTO>> getAllFeedbacks(
	    		@PageableDefault(size = 10, sort = "feedbackId") Pageable pageable) {
	        Page<FeedbackResponseDTO> feedbackPage = feedbackService.getAllFeedbacks(pageable);
	        return ResponseEntity.ok(feedbackPage);
	    }
	 
	
	 @GetMapping("/{id}")
	    public ResponseEntity<FeedbackResponseDTO> getFeedbackById(@PathVariable UUID id) {
	        Optional<FeedbackResponseDTO> feedback = feedbackService.getFeedbackById(id);
	        return feedback.map(ResponseEntity::ok)
	                       .orElseThrow(()->new FeedbackNotFoundException("Feedback Not Found!"));
	    }
	 
	 @GetMapping("/user/{userId}")
	    public ResponseEntity<List<FeedbackResponseDTO>> getFeedbackForUser(@PathVariable UUID userId) {
	        return ResponseEntity.ok(feedbackService.getFeedbackForUser(userId));
	    }
	 
	 @PutMapping("/{id}")
	    public ResponseEntity<FeedbackResponseDTO> updateFeedback(@PathVariable UUID id,
	                                                    @Valid @RequestBody FeedbackRequestDTO updatedFeedback) {
	        FeedbackResponseDTO feedback = feedbackService.updateFeedback(id, updatedFeedback);
	        return ResponseEntity.ok(feedback);
	    }
	 
	 @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteFeedback(@PathVariable UUID id) {
	        feedbackService.deleteFeedback(id);
	        return ResponseEntity.noContent().build();
	    }
	

}
