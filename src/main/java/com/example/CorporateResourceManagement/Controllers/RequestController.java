package com.example.CorporateResourceManagement.Controllers;

import com.example.CorporateResourceManagement.DTOs.RequestRequestDTO;
import com.example.CorporateResourceManagement.DTOs.RequestResponseDTO;
import com.example.CorporateResourceManagement.Entities.Request;
import com.example.CorporateResourceManagement.Entities.Status;
import com.example.CorporateResourceManagement.ServicesInterface.RequestService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/requests")
public class RequestController {

    @Autowired
    private RequestService requestService;

    @PostMapping
    public ResponseEntity<RequestResponseDTO> createRequest(@Valid @RequestBody RequestRequestDTO dto) {
        return ResponseEntity.ok(requestService.createRequest(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RequestResponseDTO> getRequestById(@PathVariable UUID id) {
        Optional<RequestResponseDTO> dto = requestService.getRequestById(id);
        return dto.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<Page<RequestResponseDTO>> getAllRequests(Pageable pageable) {
        return ResponseEntity.ok(requestService.getAllRequests(pageable));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<RequestResponseDTO>> getRequestsByStatus(@RequestParam Status status) {
        return ResponseEntity.ok(requestService.getRequestsByStatus(status));
    }
    
    @GetMapping("/resource/{resourceId}")
    public ResponseEntity<List<RequestResponseDTO>> getRequestsByResource(@PathVariable UUID resourceId) {
        return ResponseEntity.ok(requestService.getRequestsByResource(resourceId));
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<RequestResponseDTO>> getRequestsByUser(@PathVariable UUID userId) {
        List<RequestResponseDTO> requests = requestService.getRequestByUser(userId);
        return ResponseEntity.ok(requests);
    }
    
    @GetMapping("/manager/{managerId}")
    public ResponseEntity<List<RequestResponseDTO>> getRequestsForManager(@PathVariable UUID managerId)
    {
    	return ResponseEntity.ok(requestService.getRequestsForManager(managerId));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<RequestResponseDTO> updateRequestStatus(@PathVariable UUID id,
                                                                  @RequestParam Status status) {
        return ResponseEntity.ok(requestService.updateRequestStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRequest(@PathVariable UUID id) {
        requestService.deleteRequest(id);
        return ResponseEntity.noContent().build();
    }

    // Manager & Admin specific endpoints
    @PutMapping("/{id}/approve/manager")
    public ResponseEntity<RequestResponseDTO> approveByManager(@PathVariable UUID id) {
        return ResponseEntity.ok(requestService.approveByManager(id));
    }

    @PutMapping("/{id}/reject/manager")
    public ResponseEntity<RequestResponseDTO> rejectByManager(@PathVariable UUID id,
                                                   @RequestParam String comments) {
        return ResponseEntity.ok(requestService.rejectByManager(id, comments));
    }

    @PutMapping("/{id}/approve/admin")
    public ResponseEntity<RequestResponseDTO> approveByAdmin(@PathVariable UUID id) {
        return ResponseEntity.ok(requestService.approveByAdmin(id));
    }

    @PutMapping("/{id}/reject/admin")
    public ResponseEntity<RequestResponseDTO> rejectByAdmin(@PathVariable UUID id,
                                                 @RequestParam String comments) {
        return ResponseEntity.ok(requestService.rejectByAdmin(id, comments));
    }

    @PutMapping("/{id}/mark-returned")
    public ResponseEntity<RequestResponseDTO> markReturned(@PathVariable UUID id) {
        return ResponseEntity.ok(requestService.markReturned(id));
    }

    @PutMapping("/{id}/mark-not-returned")
    public ResponseEntity<RequestResponseDTO> markNotReturned(@PathVariable UUID id,
                                                   @RequestParam String comments) {
        return ResponseEntity.ok(requestService.markNotReturned(id, comments));
    }
}
