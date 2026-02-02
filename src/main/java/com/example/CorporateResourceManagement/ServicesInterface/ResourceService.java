package com.example.CorporateResourceManagement.ServicesInterface;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.CorporateResourceManagement.DTOs.ResourceRequestDTO;
import com.example.CorporateResourceManagement.DTOs.ResourceResponseDTO;
import com.example.CorporateResourceManagement.Entities.RType;
import com.example.CorporateResourceManagement.Entities.Resource;

public interface ResourceService {
	ResourceResponseDTO createResource(ResourceRequestDTO resource);
	Optional<ResourceResponseDTO> getResourceById(UUID resourceId);
	Page<ResourceResponseDTO> getAllResources(Pageable pageable);
	List<ResourceResponseDTO> getResourcesByType(RType rType);
	ResourceResponseDTO updateResource(UUID id,ResourceRequestDTO resource);
	boolean allocateResource(UUID resourceId);
	boolean deallocateResource(UUID resourceId);
	void deleteResource(UUID id);

}
