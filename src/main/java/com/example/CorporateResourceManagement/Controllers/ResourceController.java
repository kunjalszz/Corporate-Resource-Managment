package com.example.CorporateResourceManagement.Controllers;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.CorporateResourceManagement.DTOs.ResourceRequestDTO;
import com.example.CorporateResourceManagement.DTOs.ResourceResponseDTO;
import com.example.CorporateResourceManagement.Entities.RType;
import com.example.CorporateResourceManagement.ServicesInterface.ResourceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/resources")
@CrossOrigin(origins = "http://localhost:4200")

public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    // Create a new resource
    @PostMapping
    public ResponseEntity<ResourceResponseDTO> createResource(@Valid @RequestBody ResourceRequestDTO resourceRequest) {
        ResourceResponseDTO createdResource = resourceService.createResource(resourceRequest);
        return new ResponseEntity<>(createdResource, HttpStatus.CREATED);
    }

    // Get a resource by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResourceResponseDTO> getResourceById(@PathVariable UUID id) {
        Optional<ResourceResponseDTO> resource = resourceService.getResourceById(id);
        return resource.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Get all resources with pagination
    @GetMapping
    public ResponseEntity<Page<ResourceResponseDTO>> getAllResources(Pageable pageable) {
        Page<ResourceResponseDTO> resources = resourceService.getAllResources(pageable);
        return ResponseEntity.ok(resources);
    }

    // Get resources by type
    @GetMapping("/type/{rType}")
    public ResponseEntity<List<ResourceResponseDTO>> getResourcesByType(@PathVariable RType rType) {
        List<ResourceResponseDTO> resources = resourceService.getResourcesByType(rType);
        return ResponseEntity.ok(resources);
    }

    // Update a resource
    @PutMapping("/{id}")
    public ResponseEntity<ResourceResponseDTO> updateResource(@PathVariable UUID id,@Valid @RequestBody ResourceRequestDTO resourceRequest) {
        ResourceResponseDTO updated = resourceService.updateResource(id, resourceRequest);
        return ResponseEntity.ok(updated);
    }

    // Allocate resource
    @PostMapping("/{id}/allocate")
    public ResponseEntity<String> allocateResource(@PathVariable UUID id) {
        boolean success = resourceService.allocateResource(id);
        return success ? ResponseEntity.ok("Resource allocated successfully")
                       : ResponseEntity.badRequest().body("Allocation failed. Resource may be full.");
    }

    // Deallocate resource
    @PostMapping("/{id}/deallocate")
    public ResponseEntity<String> deallocateResource(@PathVariable UUID id) {
        boolean success = resourceService.deallocateResource(id);
        return success ? ResponseEntity.ok("Resource deallocated successfully")
                       : ResponseEntity.badRequest().body("Deallocation failed. Resource may be already free.");
    }

    // Delete a resource
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResource(@PathVariable UUID id) {
        resourceService.deleteResource(id);
        return ResponseEntity.noContent().build();
    }
}
