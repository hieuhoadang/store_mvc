/**
 * @author Aatrox
 * @created_date Aug 13, 2025
 */
package com.vti.backend.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 */
public class Account implements Serializable {
	 private int accountId;
	    private String email;
	    private String username;
	    private String fullName;
	    private String avatarImageName;
	    private String mobile;
	    private String address;
	    private LocalDateTime createDate;
	    private String password;
	    private int status;
	    
		public Account() {
		}

		public Account(int accountId, String email, String username, String fullName, String avatarImageName,
				String mobile, String address, LocalDateTime createDate, String password, int status) {
			this.accountId = accountId;
			this.email = email;
			this.username = username;
			this.fullName = fullName;
			this.avatarImageName = avatarImageName;
			this.mobile = mobile;
			this.address = address;
			this.createDate = createDate;
			this.password = password;
			this.status = status;
		}

		public int getAccountId() {
			return accountId;
		}

		public void setAccountId(int accountId) {
			this.accountId = accountId;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getFullName() {
			return fullName;
		}

		public void setFullName(String fullName) {
			this.fullName = fullName;
		}

		public String getAvatarImageName() {
			return avatarImageName;
		}

		public void setAvatarImageName(String avatarImageName) {
			this.avatarImageName = avatarImageName;
		}

		public String getMobile() {
			return mobile;
		}

		public void setMobile(String mobile) {
			this.mobile = mobile;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public LocalDateTime getCreateDate() {
			return createDate;
		}

		public void setCreateDate(LocalDateTime createDate) {
			this.createDate = createDate;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public int getStatus() {
			return status;
		}

		public void setStatus(int status) {
			this.status = status;
		}

		@Override
		public String toString() {
			return "Account [accountId=" + accountId + ", email=" + email + ", username=" + username + ", fullName="
					+ fullName + ", avatarImageName=" + avatarImageName + ", mobile=" + mobile + ", address=" + address
					+ ", createDate=" + createDate + ", password=" + password + ", status=" + status + "]";
		}
	    
}
