package com.example.CorporateResourceManagement.Mappers;

import com.example.CorporateResourceManagement.DTOs.RequestRequestDTO;
import com.example.CorporateResourceManagement.DTOs.RequestResponseDTO;
import com.example.CorporateResourceManagement.Entities.CorporateUser;
import com.example.CorporateResourceManagement.Entities.Request;
import com.example.CorporateResourceManagement.Entities.Resource;
import com.example.CorporateResourceManagement.Entities.Status;

public class RequestMapper {

    public static Request toEntity(RequestRequestDTO dto, CorporateUser corporateUser, Resource resource) {
        Request request = new Request();
        request.setComments(dto.getComments());
        request.setStartTime(dto.getStartTime());
        request.setEndTime(dto.getEndTime());
        request.setCorporateUser(corporateUser);
        request.setResource(resource);
        request.setStatus(Status.PENDING_MANAGER);
        return request;
    }

    public static RequestResponseDTO toDTO(Request request) {
        RequestResponseDTO dto = new RequestResponseDTO();
        dto.setRequestId(request.getRequestId());
        dto.setComments(request.getComments());
        dto.setStartTime(request.getStartTime());
        dto.setEndTime(request.getEndTime());
        dto.setRequestAt(request.getRequestAt());
        dto.setResourceId(request.getResource().getResourceId());
        dto.setCorporateUserId(request.getCorporateUser().getUserId());
        dto.setStatus(request.getStatus());
        return dto;
    }
}
