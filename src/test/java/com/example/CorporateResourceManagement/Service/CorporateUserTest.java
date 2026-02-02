package com.example.CorporateResourceManagement.Service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import com.example.CorporateResourceManagement.DTOs.CorporateUserRequestDTO;
import com.example.CorporateResourceManagement.DTOs.CorporateUserResponseDTO;
import com.example.CorporateResourceManagement.Entities.CorporateUser;
import com.example.CorporateResourceManagement.Entities.Role;
import com.example.CorporateResourceManagement.Exceptions.UserNotFoundException;
import com.example.CorporateResourceManagement.Mappers.CorporateUserMapper;
import com.example.CorporateResourceManagement.Repositories.CorporateUserRepository;
import com.example.CorporateResourceManagement.Services.CorporateUserServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

class CorporateUserTest {

    @Mock
    private CorporateUserRepository userRepository;

    @Mock
    private CorporateUserMapper userMapper;

    @InjectMocks
    private CorporateUserServiceImpl userService;

    private CorporateUser user;
    private CorporateUserResponseDTO userDto;
    private CorporateUserRequestDTO requestDto;
    
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new CorporateUser(UUID.randomUUID(), "John Doe", Role.Employee, UUID.randomUUID(), "password", "john@example.com");
        userDto = new CorporateUserResponseDTO(user.getUserId(), user.getName(), user.getRole(), user.getReportingTo(), user.getEmail());
        requestDto = new CorporateUserRequestDTO("John Doe", Role.Employee, user.getReportingTo(), "password", "john@example.com");
    }

    @Test
    void testCreateCorporateUser() {
        when(userMapper.toEntity(requestDto)).thenReturn(user);
        when(userRepository.save(user)).thenReturn(user);
        when(userMapper.toDTO(user)).thenReturn(userDto);

        CorporateUserResponseDTO result = userService.createCorporateUser(requestDto);
        assertNotNull(result);
        assertEquals(user.getName(), result.getName());
    }

    @Test
    void testGetUserByIdFound() {
        when(userRepository.findById(user.getUserId())).thenReturn(Optional.of(user));
        when(userMapper.toDTO(user)).thenReturn(userDto);

        Optional<CorporateUserResponseDTO> result = userService.getUserById(user.getUserId());
        assertTrue(result.isPresent());
        assertEquals(user.getEmail(), result.get().getEmail());
    }

    @Test
    void testGetUserByIdNotFound() {
        UUID id = UUID.randomUUID();
        when(userRepository.findById(id)).thenReturn(Optional.empty());

        Optional<CorporateUserResponseDTO> result = userService.getUserById(id);
        assertTrue(result.isEmpty());
    }

    @Test
    void testLoginSuccess() {
        when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.of(user));
        when(userMapper.toDTO(user)).thenReturn(userDto);

        Optional<CorporateUserResponseDTO> result = userService.login(user.getEmail(), "password");
        assertTrue(result.isPresent());
        assertEquals(user.getEmail(), result.get().getEmail());
    }

    @Test
    void testLoginFailureWrongPassword() {
        when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.of(user));

        Optional<CorporateUserResponseDTO> result = userService.login(user.getEmail(), "wrongpass");
        assertTrue(result.isEmpty());
    }

    @Test
    void testDeleteCorporateUserSuccess() {
        when(userRepository.existsById(user.getUserId())).thenReturn(true);

        assertDoesNotThrow(() -> userService.deleteCorporateUser(user.getUserId()));
        verify(userRepository, times(1)).deleteById(user.getUserId());
    }

    @Test
    void testDeleteCorporateUserNotFound() {
        UUID id = UUID.randomUUID();
        when(userRepository.existsById(id)).thenReturn(false);

        assertThrows(UserNotFoundException.class, () -> userService.deleteCorporateUser(id));
    }
    @Test
    void testGetUserByEmailFound() {
        when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.of(user));
        when(userMapper.toDTO(user)).thenReturn(userDto);

        Optional<CorporateUserResponseDTO> result = userService.getUserByEmail(user.getEmail());
        assertTrue(result.isPresent());
        assertEquals(user.getEmail(), result.get().getEmail());
    }

    @Test
    void testGetUserByEmailNotFound() {
        String email = "unknown@example.com";
        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());

        Optional<CorporateUserResponseDTO> result = userService.getUserByEmail(email);
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetEmployeesUnderManager() {
        UUID managerId = UUID.randomUUID();
        CorporateUser emp1 = new CorporateUser(UUID.randomUUID(), "Alice", Role.Employee, managerId, "pass", "alice@example.com");
        CorporateUser emp2 = new CorporateUser(UUID.randomUUID(), "Bob", Role.Employee, managerId, "pass", "bob@example.com");

        List<CorporateUser> employees = List.of(emp1, emp2);
        when(userRepository.findByReportingTo(managerId)).thenReturn(employees);
        when(userMapper.toDTO(emp1)).thenReturn(new CorporateUserResponseDTO(emp1.getUserId(), emp1.getName(), emp1.getRole(), emp1.getReportingTo(), emp1.getEmail()));
        when(userMapper.toDTO(emp2)).thenReturn(new CorporateUserResponseDTO(emp2.getUserId(), emp2.getName(), emp2.getRole(), emp2.getReportingTo(), emp2.getEmail()));

        List<CorporateUserResponseDTO> result = userService.getEmployeesUnderManager(managerId);
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(r -> r.getManagerId().equals(managerId)));
    }

    @Test
    void testUpdateCorporateUserSuccess() {
        CorporateUserRequestDTO updatedDto = new CorporateUserRequestDTO("Jane Doe", Role.Manager, user.getReportingTo(), "newpass", "jane@example.com");

        when(userRepository.findById(user.getUserId())).thenReturn(Optional.of(user));
        when(userRepository.save(any(CorporateUser.class))).thenAnswer(i -> i.getArguments()[0]);
        when(userMapper.toDTO(any(CorporateUser.class))).thenAnswer(i -> {
            CorporateUser u = (CorporateUser) i.getArguments()[0];
            return new CorporateUserResponseDTO(u.getUserId(), u.getName(), u.getRole(), u.getReportingTo(), u.getEmail());
        });

        CorporateUserResponseDTO updatedUser = userService.updateCorporateUser(user.getUserId(), updatedDto);

        assertEquals("Jane Doe", updatedUser.getName());
        assertEquals("jane@example.com", updatedUser.getEmail());
        assertEquals(Role.Manager, updatedUser.getRole());
    }

    @Test
    void testUpdateCorporateUserNotFound() {
        UUID id = UUID.randomUUID();
        CorporateUserRequestDTO updatedDto = new CorporateUserRequestDTO("Jane Doe", Role.Manager, UUID.randomUUID(), "newpass", "jane@example.com");

        when(userRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.updateCorporateUser(id, updatedDto));
    }

    @Test
    void testGetAllCorporateUsers() {
        Pageable pageable = mock(Pageable.class);

        CorporateUser emp1 = new CorporateUser(UUID.randomUUID(), "Alice", Role.Employee, null, "pass", "alice@example.com");
        CorporateUser emp2 = new CorporateUser(UUID.randomUUID(), "Bob", Role.Employee, null, "pass", "bob@example.com");

        Page<CorporateUser> page = new PageImpl<>(List.of(emp1, emp2));
        when(userRepository.findAll(pageable)).thenReturn(page);
        when(userMapper.toDTO(emp1)).thenReturn(new CorporateUserResponseDTO(emp1.getUserId(), emp1.getName(), emp1.getRole(), emp1.getReportingTo(), emp1.getEmail()));
        when(userMapper.toDTO(emp2)).thenReturn(new CorporateUserResponseDTO(emp2.getUserId(), emp2.getName(), emp2.getRole(), emp2.getReportingTo(), emp2.getEmail()));

        Page<CorporateUserResponseDTO> result = userService.getAllCorporateUsers(pageable);

        // Use getContent() to access the list
        List<CorporateUserResponseDTO> content = result.getContent();

        assertEquals(2, content.size());
        assertTrue(content.stream().anyMatch(u -> u.getName().equals("Alice")));
        assertTrue(content.stream().anyMatch(u -> u.getName().equals("Bob")));
    }


}
