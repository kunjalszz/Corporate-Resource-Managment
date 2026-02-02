package com.example.CorporateResourceManagement.Entities;

import java.util.UUID;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class CorporateUser {
	
	
	@Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
	private UUID userId;
	
	@NotBlank(message="NAME IS REQUIRED!")
	private String name;
	
	@Enumerated(EnumType.STRING)
    private Role role;
	
	
    @NotNull
    private UUID reportingTo;
	
	public CorporateUser(UUID userId, @NotBlank(message = "NAME IS REQUIRED!") String name, Role role,
			UUID reportingTo, @NotBlank(message = "Password is required") String password, @Email String email) {
		super();
		this.userId = userId;
		this.name = name;
		this.role = role;
		this.reportingTo = reportingTo;
		this.password = password;
		this.email = email;
	}

	public CorporateUser() {
		super();
	}

	
	public UUID getReportingTo() {
		return reportingTo;
	}

	public void setReportingTo(UUID reportingTo) {
		this.reportingTo = reportingTo;
	}


	@NotBlank(message="Password is required")
	private String password;
	
	@Email
	@NotBlank
	@Column(nullable=false,unique=true)
	private String email;

	public UUID getUserId() {
		return userId;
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

	@Override
	public String toString() {
		return "CorporateUser [userId=" + userId + ", name=" + name + ", role=" + role + ", manager=" + reportingTo
				+ ", email=" + email + "]";
	}

	

}
