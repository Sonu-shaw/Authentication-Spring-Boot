package com.example.authenticationPrac.dto;


import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
	private Long id;
	private String name;
	private String username;
	private String email;
//	private String password;
	private boolean is_login;
	private Date createdAt;
	private Date lastLogin;
	private boolean isAccountLocked;
	private Date accountLockedAt;
//	private String token;
//	private String refreshToken;
}