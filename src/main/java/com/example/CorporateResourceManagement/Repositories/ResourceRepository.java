package com.example.CorporateResourceManagement.Repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CorporateResourceManagement.Entities.RType;
import com.example.CorporateResourceManagement.Entities.Resource;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, UUID> {
	
List<Resource> findByRType(RType rType);
}
