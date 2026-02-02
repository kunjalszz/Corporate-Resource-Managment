package com.example.CorporateResourceManagement.DTOs;

import java.util.UUID;

import com.example.CorporateResourceManagement.Entities.RType;

public class ResourceResponseDTO {

    private UUID resourceId;
    private RType rType;
    private String rName;
    private int totalCount;
    private int allocatedCount;
    private int availableCount;
    private String comments;
    public ResourceResponseDTO() {
		super();
	}
	public ResourceResponseDTO(UUID resourceId, RType rType, String rName, int totalCount, int allocatedCount,
			int availableCount, String comments) {
		super();
		this.resourceId = resourceId;
		this.rType = rType;
		this.rName = rName;
		this.totalCount = totalCount;
		this.allocatedCount = allocatedCount;
		this.availableCount = availableCount;
		this.comments = comments;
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
	public int getAvailableCount() {
		return availableCount;
	}
	public void setAvailableCount(int availableCount) {
		this.availableCount = availableCount;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	
}
