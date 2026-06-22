package com.example.authenticationPrac.service;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.example.authenticationPrac.dto.UserRequestDto;
import com.example.authenticationPrac.dto.UserResponseDto;

public interface IUserService {
	public List<UserResponseDto> getAllUser();
	public UserResponseDto getById(Long id);
	public boolean deleteUser(Long id);
//	public UserDetailsService userDetailsService();
}
