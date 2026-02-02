package com.example.CorporateResourceManagement.Repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CorporateResourceManagement.Entities.CorporateUser;
import com.example.CorporateResourceManagement.Entities.Request;
import com.example.CorporateResourceManagement.Entities.Status;

@Repository
public interface RequestRepository extends JpaRepository<Request, UUID> {
	
	List<Request> findByStatus(Status status);
	
	List<Request> findByCorporateUserUserId(UUID corporateUserId);
	
	List<Request> findByCorporateUser_ReportingTo(UUID managerId);
	
	
	List<Request> findByCorporateUserAndStatus(CorporateUser user, Status status);
	
	List<Request> findByResourceResourceId(UUID resourceId);

}
