package com.example.authenticationPrac.service;

import com.example.authenticationPrac.dto.LoginDto;
import com.example.authenticationPrac.dto.LoginResponseDto;
import com.example.authenticationPrac.dto.RefreshTokenDto;
import com.example.authenticationPrac.dto.UserRequestDto;
import com.example.authenticationPrac.dto.UserResponseDto;

public interface IAuthService {
	LoginResponseDto registerUser(UserRequestDto userRequestDto);
	LoginResponseDto checkLogin(LoginDto loginDto);
	LoginResponseDto updateUser(LoginDto loginDto);
	LoginResponseDto refreshToken(RefreshTokenDto refreshTokenDto);
	public void lockUser(String username);
//	public boolean isUserLocked(String username);
}