package com.example.CorporateResourceManagement.Services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.CorporateResourceManagement.DTOs.CorporateUserRequestDTO;
import com.example.CorporateResourceManagement.DTOs.CorporateUserResponseDTO;
import com.example.CorporateResourceManagement.Entities.CorporateUser;
import com.example.CorporateResourceManagement.Exceptions.UserNotFoundException;
import com.example.CorporateResourceManagement.Mappers.CorporateUserMapper;
import com.example.CorporateResourceManagement.Repositories.CorporateUserRepository;
import com.example.CorporateResourceManagement.ServicesInterface.CorporateUserService;

import jakarta.validation.Valid;

@Service
public class CorporateUserServiceImpl implements CorporateUserService {

    @Autowired
    private CorporateUserRepository userRepository;

    @Autowired
    private CorporateUserMapper userMapper; 

    @Override
    public CorporateUserResponseDTO createCorporateUser(@Valid CorporateUserRequestDTO userDto) {
        CorporateUser user = userMapper.toEntity(userDto); 


        return userMapper.toDTO(userRepository.save(user)); 
    }
    
    @Override
    public Optional<CorporateUserResponseDTO> login(String email,String password)
    {
    	return userRepository.findByEmail(email)
    			.filter(user->user.getPassword().equals(password))
    			.map(userMapper::toDTO);
    	
    }

    @Override
    public Optional<CorporateUserResponseDTO> getUserById(UUID id) {
        return userRepository.findById(id).map(userMapper::toDTO);
    }

    @Override
    public Optional<CorporateUserResponseDTO> getUserByEmail(String email) {
        return userRepository.findByEmail(email).map(userMapper::toDTO);
    }

    @Override
    public List<CorporateUserResponseDTO> getEmployeesUnderManager(UUID managerId) {
        return userRepository.findByReportingTo(managerId)
                .stream()
                .map(userMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CorporateUserResponseDTO updateCorporateUser(UUID id, @Valid CorporateUserRequestDTO updatedUserDto) {
        CorporateUser existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));

        // Update fields
        existingUser.setName(updatedUserDto.getName());
        existingUser.setEmail(updatedUserDto.getEmail());
        existingUser.setRole(updatedUserDto.getRole());
        existingUser.setPassword(updatedUserDto.getPassword());
        existingUser.setReportingTo(updatedUserDto.getManagerId());;

        // Update manager if needed
        

        return userMapper.toDTO(userRepository.save(existingUser)); // non-static call
    }

    @Override
    public void deleteCorporateUser(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User not found with ID: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public Page<CorporateUserResponseDTO> getAllCorporateUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map(userMapper::toDTO);
    }
}
