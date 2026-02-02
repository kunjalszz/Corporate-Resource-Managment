package com.example.CorporateResourceManagement.Repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CorporateResourceManagement.Entities.CorporateUser;


@Repository
public interface CorporateUserRepository extends JpaRepository<CorporateUser, UUID> {
	//to find users by their manager id
	List<CorporateUser> findByReportingTo(UUID reportingTo);
	
	//to find user by its email
	Optional<CorporateUser> findByEmail(String email);

}
