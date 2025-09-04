package com.inventory.inventory_system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class UserLoginLogs {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(unique = true)
	private String userName;
	
	private String password;
	
	private String email;
	
	private Long noOFFailedAtempts;
	
	private String ipAddress;

	public UserLoginLogs(Long id, String userName, String password, String email, Long noOFFailedAtempts,
			String ipAddress) {
		super();
		this.id = id;
		this.userName = userName;
		this.password = password;
		this.email = email;
		this.noOFFailedAtempts = noOFFailedAtempts;
		this.ipAddress = ipAddress;
	}

	public UserLoginLogs() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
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

	public Long getNoOFFailedAtempts() {
		return noOFFailedAtempts;
	}

	public void setNoOFFailedAtempts(Long noOFFailedAtempts) {
		this.noOFFailedAtempts = noOFFailedAtempts;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	
	
	 

}
