package com.example.CorporateResourceManagement.Entities;

import java.util.UUID;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
public class Resource {
	@Id
	  @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
	private UUID resourceId;
	
	@NotNull
	@Enumerated(EnumType.STRING)
	private RType rType;
	
	@NotNull
	private String rName;
	@Min(0)
	private int totalCount;
	@Min(0)
	private int allocatedCount;
	
	private String comments;

	@Override
	public String toString() {
		return "Resource [resourceId=" + resourceId + ", rType=" + rType + ", rName=" + rName + ", totalCount="
				+ totalCount + ", allocatedCount=" + allocatedCount + ", comments=" + comments + "]";
	}

	public Resource(UUID resourceId, RType rType, @NotNull String rName, int totalCount, int allocatedCount,
			String comments) {
		super();
		this.resourceId = resourceId;
		this.rType = rType;
		this.rName = rName;
		this.totalCount = totalCount;
		this.allocatedCount = allocatedCount;
		this.comments = comments;
	}

	public Resource() {
		super();
	}

	@Transient
	public int getAvailableCount()
	{
		return Math.max(0,totalCount- allocatedCount);
	}
	
	public UUID getResourceId() {
		return resourceId;
	}

	public void setResourceId(UUID resourceId) {
		this.resourceId = resourceId;
	}

	public RType getrType() {
		return rType;
	}

	public void setrType(RType rType) {
		this.rType = rType;
	}

	public String getrName() {
		return rName;
	}

	public void setrName(String rName) {
		this.rName = rName;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	public int getAllocatedCount() {
		return allocatedCount;
	}

	public void setAllocatedCount(int allocatedCount) {
		this.allocatedCount = allocatedCount;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}
	
	
	}



