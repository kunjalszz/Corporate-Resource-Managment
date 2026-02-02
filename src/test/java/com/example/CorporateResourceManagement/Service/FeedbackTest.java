package com.example.CorporateResourceManagement.Service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import com.example.CorporateResourceManagement.DTOs.FeedbackRequestDTO;
import com.example.CorporateResourceManagement.DTOs.FeedbackResponseDTO;
import com.example.CorporateResourceManagement.Entities.CorporateUser;
import com.example.CorporateResourceManagement.Entities.Feedback;
import com.example.CorporateResourceManagement.Entities.FeedbackType;
import com.example.CorporateResourceManagement.Entities.Request;
import com.example.CorporateResourceManagement.Exceptions.ResourceNotFoundException;
import com.example.CorporateResourceManagement.Mappers.FeedbackMapper;
import com.example.CorporateResourceManagement.Repositories.CorporateUserRepository;
import com.example.CorporateResourceManagement.Repositories.FeedbackRepository;
import com.example.CorporateResourceManagement.Repositories.RequestRepository;
import com.example.CorporateResourceManagement.Services.FeedbackServiceImpl;

public class FeedbackTest {
	 @Mock
	    private FeedbackRepository feedbackRepository;

	    @Mock
	    private CorporateUserRepository userRepository;

	    @Mock
	    private RequestRepository requestRepository;

	    @Mock
	    private FeedbackMapper feedbackMapper;

	    @InjectMocks
	    private FeedbackServiceImpl feedbackService;

	    private Feedback feedback;
	    private FeedbackRequestDTO feedbackRequestDTO;
	    private FeedbackResponseDTO feedbackResponseDTO;
	    private Request request;
	    private CorporateUser user;

	    @BeforeEach
	    void setUp() {
	        MockitoAnnotations.openMocks(this);

	        UUID feedbackId = UUID.randomUUID();
	        UUID userId = UUID.randomUUID();
	        UUID requestId = UUID.randomUUID();

	        request = new Request();
	        request.setRequestId(requestId);

	        user = new CorporateUser();
	        user.setUserId(userId);
	        user.setName("John Doe");

	        feedback = new Feedback(feedbackId, "Good work", LocalDateTime.now(), request, FeedbackType.POSITIVE, userId);

	        feedbackRequestDTO = new FeedbackRequestDTO("Good work", requestId, FeedbackType.POSITIVE, userId);
	        feedbackResponseDTO = new FeedbackResponseDTO(); // assuming you have similar fields
	    }

	    @Test
	    void testGiveFeedback_Success() {
	        when(requestRepository.findById(request.getRequestId())).thenReturn(Optional.of(request));
	        when(userRepository.findById(user.getUserId())).thenReturn(Optional.of(user));
	        when(feedbackMapper.toEntity(feedbackRequestDTO, request, user)).thenReturn(feedback);
	        when(feedbackRepository.save(feedback)).thenReturn(feedback);
	        when(feedbackMapper.toDTO(feedback, user)).thenReturn(feedbackResponseDTO);

	        FeedbackResponseDTO result = feedbackService.giveFeedback(feedbackRequestDTO);

	        assertNotNull(result);
	        verify(feedbackRepository, times(1)).save(feedback);
	    }

	    @Test
	    void testGiveFeedback_RequestNotFound() {
	        when(requestRepository.findById(request.getRequestId())).thenReturn(Optional.empty());

	        assertThrows(ResourceNotFoundException.class, () -> feedbackService.giveFeedback(feedbackRequestDTO));
	    }

	    @Test
	    void testGiveFeedback_UserNotFound() {
	        when(requestRepository.findById(request.getRequestId())).thenReturn(Optional.of(request));
	        when(userRepository.findById(user.getUserId())).thenReturn(Optional.empty());

	        assertThrows(ResourceNotFoundException.class, () -> feedbackService.giveFeedback(feedbackRequestDTO));
	    }

	    @Test
	    void testGetFeedbackById_Success() {
	        when(feedbackRepository.findById(feedback.getFeedbackId())).thenReturn(Optional.of(feedback));
	        when(userRepository.findById(user.getUserId())).thenReturn(Optional.of(user));
	        when(feedbackMapper.toDTO(feedback, user)).thenReturn(feedbackResponseDTO);

	        Optional<FeedbackResponseDTO> result = feedbackService.getFeedbackById(feedback.getFeedbackId());

	        assertTrue(result.isPresent());
	        assertEquals(feedbackResponseDTO, result.get());
	    }

	    @Test
	    void testGetFeedbackById_NotFound() {
	        UUID unknownId = UUID.randomUUID();
	        when(feedbackRepository.findById(unknownId)).thenReturn(Optional.empty());

	        Optional<FeedbackResponseDTO> result = feedbackService.getFeedbackById(unknownId);
	        assertTrue(result.isEmpty());
	    }

	    @Test
	    void testUpdateFeedback_Success() {
	        when(feedbackRepository.findById(feedback.getFeedbackId())).thenReturn(Optional.of(feedback));
	        when(requestRepository.findById(request.getRequestId())).thenReturn(Optional.of(request));
	        when(userRepository.findById(user.getUserId())).thenReturn(Optional.of(user));
	        when(feedbackRepository.save(feedback)).thenReturn(feedback);
	        when(feedbackMapper.toDTO(feedback, user)).thenReturn(feedbackResponseDTO);

	        FeedbackResponseDTO result = feedbackService.updateFeedback(feedback.getFeedbackId(), feedbackRequestDTO);

	        assertNotNull(result);
	        verify(feedbackRepository, times(1)).save(feedback);
	    }

	    @Test
	    void testUpdateFeedback_FeedbackNotFound() {
	        UUID unknownId = UUID.randomUUID();
	        when(feedbackRepository.findById(unknownId)).thenReturn(Optional.empty());

	        assertThrows(ResourceNotFoundException.class, () -> feedbackService.updateFeedback(unknownId, feedbackRequestDTO));
	    }

	    @Test
	    void testGetFeedbackForUser_Success() {
	        when(feedbackRepository.findByGivenTo(user.getUserId())).thenReturn(List.of(feedback));
	        when(userRepository.findById(user.getUserId())).thenReturn(Optional.of(user));
	        when(feedbackMapper.toDTO(feedback, user)).thenReturn(feedbackResponseDTO);

	        List<FeedbackResponseDTO> result = feedbackService.getFeedbackForUser(user.getUserId());

	        assertEquals(1, result.size());
	        assertEquals(feedbackResponseDTO, result.get(0));
	    }

	    @Test
	    void testDeleteFeedback_Success() {
	        when(feedbackRepository.existsById(feedback.getFeedbackId())).thenReturn(true);

	        assertDoesNotThrow(() -> feedbackService.deleteFeedback(feedback.getFeedbackId()));
	        verify(feedbackRepository, times(1)).deleteById(feedback.getFeedbackId());
	    }

	    @Test
	    void testDeleteFeedback_NotFound() {
	        UUID unknownId = UUID.randomUUID();
	        when(feedbackRepository.existsById(unknownId)).thenReturn(false);

	        assertThrows(ResourceNotFoundException.class, () -> feedbackService.deleteFeedback(unknownId));
	    }

	    @Test
	    void testGetAllFeedbacks_Success() {
	        Pageable pageable = mock(Pageable.class);
	        Feedback feedback2 = new Feedback(UUID.randomUUID(), "Needs improvement", LocalDateTime.now(), request, FeedbackType.NEGATIVE,user.getUserId());

	        Page<Feedback> page = new PageImpl<>(List.of(feedback, feedback2));
	        when(feedbackRepository.findAll(pageable)).thenReturn(page);
	        when(userRepository.findById(user.getUserId())).thenReturn(Optional.of(user));
	        when(feedbackMapper.toDTO(feedback, user)).thenReturn(feedbackResponseDTO);
	        when(feedbackMapper.toDTO(feedback2, user)).thenReturn(feedbackResponseDTO);

	        Page<FeedbackResponseDTO> result = feedbackService.getAllFeedbacks(pageable);

	        assertEquals(2, result.getContent().size());
	        verify(feedbackRepository, times(1)).findAll(pageable);
	    }
}
