package com.example.CorporateResourceManagement.ServicesInterface;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.CorporateResourceManagement.DTOs.RequestRequestDTO;
import com.example.CorporateResourceManagement.DTOs.RequestResponseDTO;
import com.example.CorporateResourceManagement.Entities.Request;
import com.example.CorporateResourceManagement.Entities.Status;

public interface RequestService {
	RequestResponseDTO createRequest(RequestRequestDTO request); 
	List<RequestResponseDTO> getRequestsByResource(UUID resourceId);
	List<RequestResponseDTO> getRequestByUser(UUID userId);
	List<RequestResponseDTO> getRequestsForManager(UUID managerId);
    RequestResponseDTO approveByManager(UUID requestId);
    RequestResponseDTO rejectByManager(UUID requestId, String comments);
    RequestResponseDTO approveByAdmin(UUID requestId);
    RequestResponseDTO rejectByAdmin(UUID requestId, String comments);
    RequestResponseDTO markReturned(UUID requestId);
    RequestResponseDTO markNotReturned(UUID requestId, String comments);
    Optional<RequestResponseDTO> getRequestById(UUID requestId);
    Page<RequestResponseDTO> getAllRequests(Pageable pageable);
    List<RequestResponseDTO> getRequestsByStatus(Status status);
    RequestResponseDTO updateRequestStatus(UUID id,Status status);
    void deleteRequest(UUID id);

}
