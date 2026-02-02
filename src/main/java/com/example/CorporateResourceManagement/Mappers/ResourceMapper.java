package com.example.CorporateResourceManagement.Mappers;

import com.example.CorporateResourceManagement.DTOs.ResourceRequestDTO;
import com.example.CorporateResourceManagement.DTOs.ResourceResponseDTO;
import com.example.CorporateResourceManagement.Entities.Resource;

public class ResourceMapper {

    private ResourceMapper() {} // prevent instantiation

    public static ResourceResponseDTO toDTO(Resource resource) {
        if (resource == null) return null;
        

        int availableCount = resource.getTotalCount() - resource.getAllocatedCount();

        return new ResourceResponseDTO(
            resource.getResourceId(),
            resource.getrType(),
            resource.getrName(),
            resource.getTotalCount(),
            resource.getAllocatedCount(),
            availableCount,
            resource.getComments()
        );
    }

    public static Resource toEntity(ResourceRequestDTO dto) {
        if (dto == null) return null;

        Resource resource = new Resource();
        resource.setrType(dto.getrType());
        resource.setrName(dto.getrName());
        resource.setTotalCount(dto.getTotalCount());
        resource.setAllocatedCount(0);
        resource.setComments(dto.getComments());
        return resource;
    }
}
