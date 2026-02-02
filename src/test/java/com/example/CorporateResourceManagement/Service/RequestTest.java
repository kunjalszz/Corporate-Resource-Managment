package com.example.CorporateResourceManagement.Service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.CorporateResourceManagement.DTOs.RequestRequestDTO;
import com.example.CorporateResourceManagement.DTOs.RequestResponseDTO;
import com.example.CorporateResourceManagement.Entities.CorporateUser;
import com.example.CorporateResourceManagement.Entities.Request;
import com.example.CorporateResourceManagement.Entities.Resource;
import com.example.CorporateResourceManagement.Entities.Status;
import com.example.CorporateResourceManagement.Exceptions.UserNotFoundException;
import com.example.CorporateResourceManagement.Repositories.CorporateUserRepository;
import com.example.CorporateResourceManagement.Repositories.RequestRepository;
import com.example.CorporateResourceManagement.Repositories.ResourceRepository;
import com.example.CorporateResourceManagement.Services.RequestServiceImpl;

public class RequestTest {
	  @Mock
	    private RequestRepository requestRepository;

	    @Mock
	    private CorporateUserRepository corporateUserRepository;

	    @Mock
	    private ResourceRepository resourceRepository;

	    @InjectMocks
	    private RequestServiceImpl requestService;

	    private UUID userId;
	    private UUID resourceId;

	    @BeforeEach
	    void setUp() {
	        MockitoAnnotations.openMocks(this);
	        userId = UUID.randomUUID();
	        resourceId = UUID.randomUUID();
	    }

	    @Test
	    void testCreateRequest_Success() {
	        // Mock input DTO
	        RequestRequestDTO dto = new RequestRequestDTO(
	                "Need resource",
	                LocalDateTime.now().plusDays(1),
	                LocalDateTime.now().plusDays(2),
	                resourceId,
	                userId
	        );

	        // Mock entities
	        CorporateUser user = new CorporateUser();
	        user.setUserId(userId);

	        Resource resource = new Resource();
	        resource.setResourceId(resourceId);

	        Request savedRequest = new Request();
	        savedRequest.setRequestId(UUID.randomUUID());
	        savedRequest.setComments(dto.getComments());
	        savedRequest.setStartTime(dto.getStartTime());
	        savedRequest.setEndTime(dto.getEndTime());
	        savedRequest.setResource(resource);
	        savedRequest.setCorporateUser(user);
	        savedRequest.setStatus(Status.PENDING_MANAGER);

	        // Mock repository behavior
	        when(corporateUserRepository.findById(userId)).thenReturn(Optional.of(user));
	        when(resourceRepository.findById(resourceId)).thenReturn(Optional.of(resource));
	        when(requestRepository.save(any(Request.class))).thenReturn(savedRequest);

	        // Call service
	        RequestResponseDTO response = requestService.createRequest(dto);

	        // Assertions
	        assertNotNull(response);
	        assertEquals(dto.getComments(), response.getComments());

	        // Verify repository calls
	        verify(requestRepository, times(1)).save(any(Request.class));
	        verify(corporateUserRepository, times(1)).findById(userId);
	        verify(resourceRepository, times(1)).findById(resourceId);
	    }

	    @Test
	    void testCreateRequest_UserNotFound() {
	        RequestRequestDTO dto = new RequestRequestDTO(
	                "Test",
	                LocalDateTime.now(),
	                LocalDateTime.now().plusDays(1),
	                resourceId,
	                userId
	        );

	        // Mock user not found
	        when(corporateUserRepository.findById(userId)).thenReturn(Optional.empty());

	        // Expect exception
	        assertThrows(UserNotFoundException.class, () -> requestService.createRequest(dto));
	    }
	    
	    @Test
	    void testApproveByManager_Success() {
	        UUID requestId = UUID.randomUUID();
	        UUID resourceId=UUID.randomUUID();
	        UUID userId=UUID.randomUUID();
	        Resource resource=new Resource();
	        resource.setResourceId(resourceId);
	        CorporateUser user = new CorporateUser();
	        user.setUserId(userId);

	        Request request = new Request();
	        request.setRequestId(requestId);
	        request.setResource(resource);
	        request.setCorporateUser(user);
	        request.setStatus(Status.PENDING_MANAGER);

	        when(requestRepository.findById(requestId)).thenReturn(Optional.of(request));
	        when(requestRepository.save(any(Request.class))).thenAnswer(i -> i.getArguments()[0]);

	        RequestResponseDTO response = requestService.approveByManager(requestId);

	        assertNotNull(response);
	        assertEquals(Status.PENDING_ADMIN, response.getStatus());

	        verify(requestRepository, times(1)).findById(requestId);
	        verify(requestRepository, times(1)).save(any(Request.class));
	    }

	    @Test
	    void testRejectByAdmin_Success() {
	        UUID requestId = UUID.randomUUID();
	        String comments = "Not approved";
	        UUID resourceId=UUID.randomUUID();
	        UUID userId=UUID.randomUUID();
	        Resource resource=new Resource();
	        resource.setResourceId(resourceId);
	        CorporateUser user = new CorporateUser();
	        user.setUserId(userId);

	        Request request = new Request();
	        request.setRequestId(requestId);
	        request.setResource(resource);
	        request.setCorporateUser(user);
	        request.setStatus(Status.PENDING_ADMIN);

	        when(requestRepository.findById(requestId)).thenReturn(Optional.of(request));
	        when(requestRepository.save(any(Request.class))).thenAnswer(i -> i.getArguments()[0]);

	        RequestResponseDTO response = requestService.rejectByAdmin(requestId, comments);

	        assertNotNull(response);
	        assertEquals(Status.REJECTED_ADMIN, response.getStatus());
	        assertEquals(comments, request.getComments());

	        verify(requestRepository, times(1)).findById(requestId);
	        verify(requestRepository, times(1)).save(any(Request.class));
	    }

	    @Test
	    void testGetRequestsByStatus_Success() {
	        Status status = Status.PENDING_MANAGER;
	        UUID resourceId=UUID.randomUUID();
	        UUID userId=UUID.randomUUID();
	        Resource resource=new Resource();
	        resource.setResourceId(resourceId);
	        CorporateUser user = new CorporateUser();
	        user.setUserId(userId);

	        Request request1 = new Request();
	        request1.setRequestId(UUID.randomUUID());
	        request1.setStatus(status);
	        request1.setResource(resource);
	        request1.setCorporateUser(user);

	        Request request2 = new Request();
	        request2.setRequestId(UUID.randomUUID());
	        request2.setStatus(status);
	        request2.setResource(resource);
	        request2.setCorporateUser(user);

	        when(requestRepository.findByStatus(status)).thenReturn(List.of(request1, request2));

	        var responses = requestService.getRequestsByStatus(status);

	        assertNotNull(responses);
	        assertEquals(2, responses.size());
	        assertTrue(responses.stream().allMatch(r -> r.getStatus() == status));

	        verify(requestRepository, times(1)).findByStatus(status);
	    }

	    @Test
	    void testGetRequestById_Success() {
	        UUID requestId = UUID.randomUUID();
	        UUID resourceId=UUID.randomUUID();
	        UUID userId=UUID.randomUUID();
	        Resource resource=new Resource();
	        resource.setResourceId(resourceId);
	        CorporateUser user = new CorporateUser();
	        user.setUserId(userId);
	        Request request = new Request();
	        request.setRequestId(requestId);
	        request.setResource(resource);
	        request.setCorporateUser(user);
	        request.setStatus(Status.PENDING_MANAGER);

	        when(requestRepository.findById(requestId)).thenReturn(Optional.of(request));

	        var responseOpt = requestService.getRequestById(requestId);

	        assertTrue(responseOpt.isPresent());
	        assertEquals(requestId, responseOpt.get().getRequestId());
	        request.setResource(resource);
	        request.setCorporateUser(user);
	        request.setStatus(Status.PENDING_MANAGER);

	        verify(requestRepository, times(1)).findById(requestId);
	    }

	    @Test
	    void testDeleteRequest_Success() {
	        UUID requestId = UUID.randomUUID();

	        when(requestRepository.existsById(requestId)).thenReturn(true);
	        doNothing().when(requestRepository).deleteById(requestId);

	        assertDoesNotThrow(() -> requestService.deleteRequest(requestId));

	        verify(requestRepository, times(1)).existsById(requestId);
	        verify(requestRepository, times(1)).deleteById(requestId);
	    }

	    @Test
	    void testDeleteRequest_NotFound() {
	        UUID requestId = UUID.randomUUID();

	        when(requestRepository.existsById(requestId)).thenReturn(false);

	        assertThrows(RuntimeException.class, () -> requestService.deleteRequest(requestId));

	        verify(requestRepository, times(1)).existsById(requestId);
	        verify(requestRepository, never()).deleteById(requestId);
	    }


}
