package com.example.CorporateResourceManagement.Repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CorporateResourceManagement.Entities.Feedback;

@Repository
public interface FeedbackRepository  extends JpaRepository<Feedback, 
UUID>{
	
	 List<Feedback> findByGivenTo(UUID userId);
}
