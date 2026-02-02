package com.example.CorporateResourceManagement.DTOs;

import java.util.UUID;

import com.example.CorporateResourceManagement.Entities.Role;

public class CorporateUserResponseDTO {

	 private UUID userId;
	    private String name;
	    private Role role;
	    private UUID managerId;
	    private String email;
	    public UUID getUserId() {
			return userId;
		}
		public CorporateUserResponseDTO() {
			super();
		}
		public CorporateUserResponseDTO(UUID userId, String name, Role role, UUID managerId, String email) {
			super();
			this.userId = userId;
			this.name = name;
			this.role = role;
			this.managerId = managerId;
			this.email = email;
		}
		public void setUserId(UUID userId) {
			this.userId = userId;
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
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		
}
