package com.example.CorporateResourceManagement.Mappers;

import org.springframework.stereotype.Component;

import com.example.CorporateResourceManagement.DTOs.CorporateUserRequestDTO;
import com.example.CorporateResourceManagement.DTOs.CorporateUserResponseDTO;
import com.example.CorporateResourceManagement.Entities.CorporateUser;

@Component
public class CorporateUserMapper {

    public CorporateUserResponseDTO toDTO(CorporateUser entity) {
        if (entity == null) {
            return null;
        }
        return new CorporateUserResponseDTO(
                entity.getUserId(),
                entity.getName(),
                entity.getRole(),
                entity.getReportingTo(),
                entity.getEmail()
        );
    }

    public CorporateUser toEntity(CorporateUserRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        CorporateUser user = new CorporateUser();
        user.setName(dto.getName());
        user.setRole(dto.getRole());
        user.setPassword(dto.getPassword());
        user.setEmail(dto.getEmail());
        user.setReportingTo(dto.getManagerId());
        // Manager will be set separately in service after fetching from DB
        return user;
    }
}
