package com.wipro.sgs.entity;
import java.util.*;

public class User {
	private String userId;
	private String Name;
	private String ContactNumber;
	public User(String userId, String name, String contactNumber) {
		
		this.userId = userId;
		this.Name = name;
		this.ContactNumber = contactNumber;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getContactNumber() {
		return ContactNumber;
	}
	public void setContactNumber(String contactNumber) {
		ContactNumber = contactNumber;
	}

}
