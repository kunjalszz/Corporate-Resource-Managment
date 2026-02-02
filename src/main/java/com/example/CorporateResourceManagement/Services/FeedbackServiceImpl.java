package com.example.CorporateResourceManagement.Services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.CorporateResourceManagement.DTOs.FeedbackRequestDTO;
import com.example.CorporateResourceManagement.DTOs.FeedbackResponseDTO;
import com.example.CorporateResourceManagement.Entities.CorporateUser;
import com.example.CorporateResourceManagement.Entities.Feedback;
import com.example.CorporateResourceManagement.Entities.Request;
import com.example.CorporateResourceManagement.Exceptions.ResourceNotFoundException;
import com.example.CorporateResourceManagement.Mappers.FeedbackMapper;
import com.example.CorporateResourceManagement.Repositories.CorporateUserRepository;
import com.example.CorporateResourceManagement.Repositories.FeedbackRepository;
import com.example.CorporateResourceManagement.Repositories.RequestRepository;
import com.example.CorporateResourceManagement.ServicesInterface.FeedbackService;

import jakarta.validation.Valid;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private CorporateUserRepository userRepository;

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private FeedbackMapper feedbackMapper;

    @Override
    public FeedbackResponseDTO giveFeedback(@Valid FeedbackRequestDTO feedbackDto) {
        Request request = requestRepository.findById(feedbackDto.getRequestId())
                .orElseThrow(() -> new ResourceNotFoundException("Request not found with ID: " + feedbackDto.getRequestId()));

        CorporateUser givenTo = userRepository.findById(feedbackDto.getGivenToId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + feedbackDto.getGivenToId()));

        Feedback feedback = feedbackMapper.toEntity(feedbackDto, request, givenTo);
        feedback.setFeedbackAt(LocalDateTime.now());
        return feedbackMapper.toDTO(feedbackRepository.save(feedback),givenTo);
    }

    @Override
    public Optional<FeedbackResponseDTO> getFeedbackById(UUID id) {
        return feedbackRepository.findById(id)
                .map(feedback -> {
                    CorporateUser givenToUser = null;
                    if (feedback.getGivenTo() != null) {
                        givenToUser = userRepository.findById(feedback.getGivenTo()).orElse(null);
                    }
                    return feedbackMapper.toDTO(feedback, givenToUser);
                });
    }

    @Override
    public List<FeedbackResponseDTO> getFeedbackForUser(UUID userId) {
        return feedbackRepository.findByGivenTo(userId)
                .stream()
                .map(feedback -> {
                    CorporateUser givenToUser = null;
                    if (feedback.getGivenTo() != null) {
                        givenToUser = userRepository.findById(feedback.getGivenTo()).orElse(null);
                    }
                    return feedbackMapper.toDTO(feedback, givenToUser);
                })
                .collect(Collectors.toList());
    }

    @Override
    public FeedbackResponseDTO updateFeedback(UUID id, FeedbackRequestDTO feedbackDto) {
        Feedback existingFeedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback not found with ID: " + id));

        Request request = requestRepository.findById(feedbackDto.getRequestId())
                .orElseThrow(() -> new ResourceNotFoundException("Request not found with ID: " + feedbackDto.getRequestId()));

        CorporateUser givenTo = userRepository.findById(feedbackDto.getGivenToId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + feedbackDto.getGivenToId()));

        existingFeedback.setComments(feedbackDto.getComments());
        existingFeedback.setFeedbackAt(LocalDateTime.now());
        existingFeedback.setFeedbackType(feedbackDto.getFeedbackType());
        existingFeedback.setRequest(request);
        existingFeedback.setGivenTo(feedbackDto.getGivenToId());

        return feedbackMapper.toDTO(feedbackRepository.save(existingFeedback),givenTo);
    }

    @Override
    public void deleteFeedback(UUID id) {
        if (!feedbackRepository.existsById(id)) {
            throw new ResourceNotFoundException("Feedback not found with ID: " + id);
        }
        feedbackRepository.deleteById(id);
    }

    @Override
    public Page<FeedbackResponseDTO> getAllFeedbacks(Pageable pageable) {
        return feedbackRepository.findAll(pageable)
                .map(feedback -> {
                    CorporateUser givenToUser = null;
                    if (feedback.getGivenTo() != null) {
                        givenToUser =userRepository.findById(feedback.getGivenTo()).orElse(null);
                    }
                    return feedbackMapper.toDTO(feedback, givenToUser);
                });
    }
}
