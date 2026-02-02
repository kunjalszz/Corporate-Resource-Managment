package com.example.CorporateResourceManagement.DTOs;

import java.util.UUID;

import com.example.CorporateResourceManagement.Entities.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CorporateUserRequestDTO {
	
	 @NotBlank(message = "Name is required")
	    private String name;
	 
	 @NotNull(message = "Role is required")
	    private Role role;
	 
	  private UUID managerId;
	  
	  @NotBlank(message = "Password is required")
	  @Size(min = 6, message = "Password must be at least 6 characters")
	    private String password;
	  @NotBlank(message = "Email is required")
	    @Email(message = "Email should be valid")
	    private String email;
	  
	    public CorporateUserRequestDTO(@NotBlank(message = "Name is required") String name,
			@NotNull(message = "Role is required") Role role, UUID managerId,
			@NotBlank(message = "Password is required") @Size(min = 6, message = "Password must be at least 6 characters") String password,
			@NotBlank(message = "Email is required") @Email(message = "Email should be valid") String email) {
		super();
		this.name = name;
		this.role = role;
		this.managerId = managerId;
		this.password = password;
		this.email = email;
	}

		public CorporateUserRequestDTO() {
		super();
	}

		public String getName() {
		return name;
	}

	  public void setName(String name) {
		  this.name = name;
	  }

	  public Role getRole() {
		  return role;
	  }

	  public void setRole(Role role) {
		  this.role = role;
	  }

	  public UUID getManagerId() {
		  return managerId;
	  }

	  public void setManagerId(UUID managerId) {
		  this.managerId = managerId;
	  }

	  public String getPassword() {
		  return password;
	  }

	  public void setPassword(String password) {
		  this.password = password;
	  }

	  public String getEmail() {
		  return email;
	  }

	  public void setEmail(String email) {
		  this.email = email;
	  }

		

}
