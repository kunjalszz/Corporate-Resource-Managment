package com.example.CorporateResourceManagement.ServicesInterface;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.CorporateResourceManagement.DTOs.FeedbackRequestDTO;
import com.example.CorporateResourceManagement.DTOs.FeedbackResponseDTO;
import com.example.CorporateResourceManagement.Entities.Feedback;

import jakarta.validation.Valid;

public interface FeedbackService {
	FeedbackResponseDTO giveFeedback(@Valid FeedbackRequestDTO feedback);
	Optional<FeedbackResponseDTO> getFeedbackById(UUID id);
	List<FeedbackResponseDTO> getFeedbackForUser(UUID userId);
	 FeedbackResponseDTO updateFeedback(UUID id, FeedbackRequestDTO feedback);
	    
	    void deleteFeedback(UUID id);
		Page<FeedbackResponseDTO> getAllFeedbacks(Pageable pageable);

}
