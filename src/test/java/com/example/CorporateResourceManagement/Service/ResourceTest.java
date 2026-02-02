package com.example.CorporateResourceManagement.Service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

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

import com.example.CorporateResourceManagement.DTOs.ResourceRequestDTO;
import com.example.CorporateResourceManagement.DTOs.ResourceResponseDTO;
import com.example.CorporateResourceManagement.Entities.RType;
import com.example.CorporateResourceManagement.Entities.Resource;
import com.example.CorporateResourceManagement.Exceptions.ResourceNotFoundException;
import com.example.CorporateResourceManagement.Repositories.ResourceRepository;
import com.example.CorporateResourceManagement.ServicesImplementation.ResourceServiceImpl;

import java.util.Arrays;

public class ResourceTest {

    @Mock
    private ResourceRepository resourceRepository;

    @InjectMocks
    private ResourceServiceImpl resourceService;

    private UUID resourceId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        resourceId = UUID.randomUUID();
    }

    @Test
    void testCreateResource_Success() {
        ResourceRequestDTO dto = new ResourceRequestDTO(RType.HARDWARE, "Laptop", 10, 0, "For dev team");
        Resource resource = new Resource();
        resource.setResourceId(resourceId);
        resource.setrType(dto.getrType());
        resource.setrName(dto.getrName());
        resource.setTotalCount(dto.getTotalCount());
        resource.setAllocatedCount(0);
        resource.setComments(dto.getComments());

        when(resourceRepository.save(any(Resource.class))).thenReturn(resource);

        ResourceResponseDTO response = resourceService.createResource(dto);

        assertNotNull(response);
        assertEquals(dto.getrName(), response.getrName());
        assertEquals(10, response.getTotalCount());
        assertEquals(0, response.getAllocatedCount());

        verify(resourceRepository, times(1)).save(any(Resource.class));
    }

    @Test
    void testGetResourceById_Success() {
        Resource resource = new Resource();
        resource.setResourceId(resourceId);
        resource.setrName("Laptop");

        when(resourceRepository.findById(resourceId)).thenReturn(Optional.of(resource));

        Optional<ResourceResponseDTO> responseOpt = resourceService.getResourceById(resourceId);

        assertTrue(responseOpt.isPresent());
        assertEquals("Laptop", responseOpt.get().getrName());
        verify(resourceRepository, times(1)).findById(resourceId);
    }

    @Test
    void testUpdateResource_Success() {
        ResourceRequestDTO dto = new ResourceRequestDTO(RType.HARDWARE, "Monitor", 5, 0, "For testing");

        Resource existing = new Resource();
        existing.setResourceId(resourceId);
        existing.setrName("Old Monitor");
        existing.setTotalCount(3);
        existing.setAllocatedCount(1);

        when(resourceRepository.findById(resourceId)).thenReturn(Optional.of(existing));
        when(resourceRepository.save(any(Resource.class))).thenAnswer(i -> i.getArguments()[0]);

        ResourceResponseDTO updated = resourceService.updateResource(resourceId, dto);

        assertEquals("Monitor", updated.getrName());
        assertEquals(5, updated.getTotalCount());
        verify(resourceRepository, times(1)).save(any(Resource.class));
    }

    @Test
    void testAllocateResource_Success() {
        Resource resource = new Resource();
        resource.setResourceId(resourceId);
        resource.setTotalCount(5);
        resource.setAllocatedCount(2);

        when(resourceRepository.findById(resourceId)).thenReturn(Optional.of(resource));
        when(resourceRepository.save(any(Resource.class))).thenAnswer(i -> i.getArguments()[0]);

        boolean result = resourceService.allocateResource(resourceId);

        assertTrue(result);
        assertEquals(3, resource.getAllocatedCount());
    }

    @Test
    void testDeallocateResource_Success() {
        Resource resource = new Resource();
        resource.setResourceId(resourceId);
        resource.setAllocatedCount(3);

        when(resourceRepository.findById(resourceId)).thenReturn(Optional.of(resource));
        when(resourceRepository.save(any(Resource.class))).thenAnswer(i -> i.getArguments()[0]);

        boolean result = resourceService.deallocateResource(resourceId);

        assertTrue(result);
        assertEquals(2, resource.getAllocatedCount());
    }

    @Test
    void testDeleteResource() {
        doNothing().when(resourceRepository).deleteById(resourceId);

        assertDoesNotThrow(() -> resourceService.deleteResource(resourceId));
        verify(resourceRepository, times(1)).deleteById(resourceId);
    }

    @Test
    void testGetResourcesByType() {
        Resource r1 = new Resource();
        r1.setResourceId(UUID.randomUUID());
        r1.setrType(RType.SOFTWARE);

        Resource r2 = new Resource();
        r2.setResourceId(UUID.randomUUID());
        r2.setrType(RType.SOFTWARE);

        when(resourceRepository.findByRType(RType.SOFTWARE)).thenReturn(Arrays.asList(r1, r2));

        var list = resourceService.getResourcesByType(RType.SOFTWARE);

        assertEquals(2, list.size());
        assertTrue(list.stream().allMatch(r -> r.getrType() == RType.SOFTWARE));
    }
}

