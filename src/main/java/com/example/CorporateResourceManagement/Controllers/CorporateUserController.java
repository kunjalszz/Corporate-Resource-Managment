package com.example.CorporateResourceManagement.Controllers;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.CorporateResourceManagement.DTOs.CorporateUserRequestDTO;
import com.example.CorporateResourceManagement.DTOs.CorporateUserResponseDTO;
import com.example.CorporateResourceManagement.Exceptions.UserNotFoundException;
import com.example.CorporateResourceManagement.ServicesInterface.CorporateUserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class CorporateUserController {

    private final CorporateUserService corporateUserService;

    @Autowired
    public CorporateUserController(CorporateUserService corporateUserService) {
        this.corporateUserService = corporateUserService;
    }

    // Create user
    @PostMapping
    public ResponseEntity<CorporateUserResponseDTO> createCorporateUser(
            @Valid @RequestBody CorporateUserRequestDTO requestDTO) {
        CorporateUserResponseDTO savedUser = corporateUserService.createCorporateUser(requestDTO);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }
    
    
    @PostMapping("/login")
    public ResponseEntity<CorporateUserResponseDTO> login(@RequestBody Map<String,String> loginData)
    {
    	String email=loginData.get("email");
    	String password=loginData.get("password");
    	
    	CorporateUserResponseDTO userResponseDTO=corporateUserService.login(email, password)
    			.orElseThrow(()->new UserNotFoundException("Invalid Email or Password"));
    	return ResponseEntity.ok(userResponseDTO);
    	
    }
    
    // Get all users with pagination
    @GetMapping
    public ResponseEntity<Page<CorporateUserResponseDTO>> getAllUsers(
            @PageableDefault(size = 10, sort = "userId") Pageable pageable) {
        Page<CorporateUserResponseDTO> users = corporateUserService.getAllCorporateUsers(pageable);
        return ResponseEntity.ok(users);
    }

    // Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<CorporateUserResponseDTO> getUserById(@PathVariable UUID id) {
        CorporateUserResponseDTO user = corporateUserService.getUserById(id)
                .orElseThrow(() -> new UserNotFoundException("User Not Found: " + id));
        return ResponseEntity.ok(user);
    }

    // Get user by email
    @GetMapping("/email/{email}")
    public ResponseEntity<CorporateUserResponseDTO> getUserByEmail(@PathVariable String email) {
        CorporateUserResponseDTO user = corporateUserService.getUserByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
        return ResponseEntity.ok(user);
    }

    // Get employees under a specific manager
    @GetMapping("/manager/{managerId}")
    public ResponseEntity<List<CorporateUserResponseDTO>> getEmployeesUnderManager(@PathVariable UUID managerId) {
        List<CorporateUserResponseDTO> employees = corporateUserService.getEmployeesUnderManager(managerId);
        return ResponseEntity.ok(employees);
    }

    // Update user
    @PutMapping("/{id}")
    public ResponseEntity<CorporateUserResponseDTO> updateUser(
            @PathVariable UUID id,
            @Valid @RequestBody CorporateUserRequestDTO requestDTO) {
        CorporateUserResponseDTO updatedUser = corporateUserService.updateCorporateUser(id, requestDTO);
        return ResponseEntity.ok(updatedUser);
    }

    // Delete user
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        corporateUserService.deleteCorporateUser(id);
        return ResponseEntity.noContent().build();
    }
}
