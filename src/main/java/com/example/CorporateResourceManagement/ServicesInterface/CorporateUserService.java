package com.example.CorporateResourceManagement.ServicesInterface;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.CorporateResourceManagement.DTOs.CorporateUserRequestDTO;
import com.example.CorporateResourceManagement.DTOs.CorporateUserResponseDTO;

import jakarta.validation.Valid;

public interface CorporateUserService {

    CorporateUserResponseDTO createCorporateUser(@Valid CorporateUserRequestDTO userDto);
    
    Optional<CorporateUserResponseDTO> login(String email,String password);

    Optional<CorporateUserResponseDTO> getUserById(UUID id);

    Optional<CorporateUserResponseDTO> getUserByEmail(String email);

    List<CorporateUserResponseDTO> getEmployeesUnderManager(UUID managerId);

    CorporateUserResponseDTO updateCorporateUser(UUID id, @Valid CorporateUserRequestDTO updatedUserDto);

    void deleteCorporateUser(UUID id);

    Page<CorporateUserResponseDTO> getAllCorporateUsers(Pageable pageable);
}
