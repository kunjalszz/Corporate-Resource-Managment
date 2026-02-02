package com.example.CorporateResourceManagement.ServicesImplementation;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.CorporateResourceManagement.DTOs.ResourceRequestDTO;
import com.example.CorporateResourceManagement.DTOs.ResourceResponseDTO;
import com.example.CorporateResourceManagement.Entities.RType;
import com.example.CorporateResourceManagement.Entities.Resource;
import com.example.CorporateResourceManagement.Exceptions.ResourceNotFoundException;
import com.example.CorporateResourceManagement.Mappers.ResourceMapper;
import com.example.CorporateResourceManagement.Repositories.ResourceRepository;
import com.example.CorporateResourceManagement.ServicesInterface.ResourceService;

import jakarta.transaction.Transactional;

@Service
public class ResourceServiceImpl implements ResourceService {

    @Autowired
    private ResourceRepository resourceRepository;

    @Override
    public ResourceResponseDTO createResource(ResourceRequestDTO resourceDTO) {
        Resource resource = ResourceMapper.toEntity(resourceDTO);
        return ResourceMapper.toDTO(resourceRepository.save(resource));
    }

    @Override
    public Optional<ResourceResponseDTO> getResourceById(UUID resourceId) {
        return resourceRepository.findById(resourceId).map(ResourceMapper::toDTO);
    }

    @Override
    public Page<ResourceResponseDTO> getAllResources(Pageable pageable) {
        return resourceRepository.findAll(pageable).map(ResourceMapper::toDTO);
    }

    @Override
    public List<ResourceResponseDTO> getResourcesByType(RType rType) {
        return resourceRepository.findByRType(rType)
                .stream()
                .map(ResourceMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ResourceResponseDTO updateResource(UUID id, ResourceRequestDTO resourceDTO) {
        Resource resource= resourceRepository.findById(id).map(existing -> {
            existing.setrType(resourceDTO.getrType());
            existing.setrName(resourceDTO.getrName());
            existing.setTotalCount(resourceDTO.getTotalCount());
            existing.setAllocatedCount(resourceDTO.getAllocatedCount());
            existing.setComments(resourceDTO.getComments());
            return resourceRepository.save(existing);
        }).orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        
        return ResourceMapper.toDTO(resource);
    }

    @Override
    @Transactional
    public boolean allocateResource(UUID resourceId) {
        return resourceRepository.findById(resourceId).map(resource -> {
            if (resource.getAllocatedCount() < resource.getTotalCount()) {
                resource.setAllocatedCount(resource.getAllocatedCount() + 1);
                resourceRepository.save(resource);
                return true;
            }
            return false;
        }).orElse(false);
    }

    @Override
    @Transactional
    public boolean deallocateResource(UUID resourceId) {
        return resourceRepository.findById(resourceId).map(resource -> {
            if (resource.getAllocatedCount() > 0) {
                resource.setAllocatedCount(resource.getAllocatedCount() - 1);
                resourceRepository.save(resource);
                return true;
            }
            return false;
        }).orElse(false);
    }

    @Override
    public void deleteResource(UUID id) {
        resourceRepository.deleteById(id);
    }
}
