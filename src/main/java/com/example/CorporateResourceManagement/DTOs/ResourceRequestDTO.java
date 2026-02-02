package com.example.CorporateResourceManagement.DTOs;

import com.example.CorporateResourceManagement.Entities.RType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ResourceRequestDTO {

    @NotNull
    private RType rType;

    @NotNull
    private String rName;
@Min(0)
    private int totalCount;
@Min(value = 0, message = "Allocated count cannot be negative")
private int allocatedCount;
    public void setAllocatedCount(int allocatedCount) {
	this.allocatedCount = allocatedCount;
}
	private String comments;
    public RType getrType() {
		return rType;
	}
	public ResourceRequestDTO(@NotNull RType rType, @NotNull String rName, @Min(0) int totalCount,
			@Min(value = 0, message = "Allocated count cannot be negative") int allocatedCount, String comments) {
		super();
		this.rType = rType;
		this.rName = rName;
		this.totalCount = totalCount;
		this.allocatedCount = allocatedCount;
		this.comments = comments;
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
	public ResourceRequestDTO() {
		super();
	}
	public ResourceRequestDTO(@NotNull RType rType, @NotNull String rName, int totalCount,
			String comments) {
		super();
		this.rType = rType;
		this.rName = rName;
		this.totalCount = totalCount;
	
		this.comments = comments;
	}

	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public int getAllocatedCount() {
		// TODO Auto-generated method stub
		return 0;
	}
	
}
