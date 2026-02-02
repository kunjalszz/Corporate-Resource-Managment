package com.example.CorporateResourceManagement.Services;

import com.example.CorporateResourceManagement.DTOs.RequestRequestDTO;
import com.example.CorporateResourceManagement.DTOs.RequestResponseDTO;
import com.example.CorporateResourceManagement.Entities.*;
import com.example.CorporateResourceManagement.Exceptions.RequestNotFoundException;
import com.example.CorporateResourceManagement.Exceptions.ResourceNotFoundException;
import com.example.CorporateResourceManagement.Exceptions.UserNotFoundException;
import com.example.CorporateResourceManagement.Mappers.RequestMapper;
import com.example.CorporateResourceManagement.Repositories.CorporateUserRepository;
import com.example.CorporateResourceManagement.Repositories.RequestRepository;
import com.example.CorporateResourceManagement.Repositories.ResourceRepository;
import com.example.CorporateResourceManagement.ServicesInterface.RequestService;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RequestServiceImpl implements RequestService {

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private CorporateUserRepository corporateUserRepository;

    @Autowired
    private ResourceRepository resourceRepository;

    @Override
    public RequestResponseDTO createRequest(RequestRequestDTO dto) {
        CorporateUser user = corporateUserRepository.findById(dto.getCorporateUserId())
                .orElseThrow(() -> new UserNotFoundException("CorporateUser not found"));

        Resource resource = resourceRepository.findById(dto.getResourceId())
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));

        Request request = RequestMapper.toEntity(dto, user, resource);
        request.setRequestAt(LocalDateTime.now());
        request.setStatus(Status.PENDING_MANAGER);

        Request saved = requestRepository.save(request);
        return RequestMapper.toDTO(saved);
    }
    
    @Override
    public List<RequestResponseDTO> getRequestsByResource(UUID resourceId) {
        List<Request> requests = requestRepository.findByResourceResourceId(resourceId);
        return requests.stream().map(RequestMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public RequestResponseDTO approveByManager(UUID requestId) {
        return changeStatus(requestId, Status.PENDING_ADMIN, null);
    }

    @Override
    public RequestResponseDTO rejectByManager(UUID requestId, String comments) {
        return changeStatus(requestId, Status.REJECTED_MANAGER, comments);
    }

    @Override
    public RequestResponseDTO approveByAdmin(UUID requestId) {
        return changeStatus(requestId, Status.APPROVED_ADMIN, null);
    }

    @Override
    public RequestResponseDTO rejectByAdmin(UUID requestId, String comments) {
        return changeStatus(requestId, Status.REJECTED_ADMIN, comments);
    }

    @Override
    public RequestResponseDTO markReturned(UUID requestId) {
        return changeStatus(requestId, Status.RETURNED, null);
    }

    @Override
    public RequestResponseDTO markNotReturned(UUID requestId, String comments) {
        return changeStatus(requestId, Status.NOT_RETURNED, comments);
    }

    @Override
    public Optional<RequestResponseDTO> getRequestById(UUID requestId) {
        return requestRepository.findById(requestId).map(RequestMapper::toDTO);
    }

    @Override
    public Page<RequestResponseDTO> getAllRequests(Pageable pageable) {
        return requestRepository.findAll(pageable).map(RequestMapper::toDTO);
    }

    @Override
    public List<RequestResponseDTO> getRequestsByStatus(Status status) {
        return requestRepository.findByStatus(status)
                .stream()
                .map(RequestMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RequestResponseDTO updateRequestStatus(UUID id, Status status) {
        Request request = requestRepository.findById(id)
                .orElseThrow(() -> new RequestNotFoundException("Request not found"));

        request.setStatus(status);
        return RequestMapper.toDTO(requestRepository.save(request));
    }

    @Override
    public void deleteRequest(UUID id) {
        if (!requestRepository.existsById(id)) {
            throw new RequestNotFoundException("Request not found");
        }
        requestRepository.deleteById(id);
    }

    private RequestResponseDTO changeStatus(UUID requestId, Status status, String comments) {
        Request request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RequestNotFoundException("Request not found"));
        request.setStatus(status);
        if (comments != null && !comments.isBlank()) {
            request.setComments(comments);
        }
        return RequestMapper.toDTO(requestRepository.save(request));
    }

	@Override
	public List<RequestResponseDTO> getRequestByUser(UUID userId) {
		List<Request> requests=requestRepository.findByCorporateUserUserId(userId);
		
		return requests.stream().map(req->RequestMapper.toDTO(req)).collect(Collectors.toList());
		
	}

	@Override
	public List<RequestResponseDTO> getRequestsForManager(UUID managerId) {
		// TODO Auto-generated method stub
		List<Request> requests=requestRepository.findByCorporateUser_ReportingTo(managerId);
		return requests.stream()
				.map(request->new RequestResponseDTO(
						request.getRequestId(),
                        request.getComments(),
                        request.getStartTime(),
                        request.getEndTime(),
                        request.getRequestAt(),
                        request.getResource().getResourceId(),
                        request.getCorporateUser().getUserId(),
                        request.getStatus()
						))
				.toList();
	}
}
