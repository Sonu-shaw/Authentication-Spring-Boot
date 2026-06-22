package com.example.authenticationPrac.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.authenticationPrac.dto.LoginDto;
import com.example.authenticationPrac.dto.LoginResponseDto;
import com.example.authenticationPrac.dto.RefreshTokenDto;
import com.example.authenticationPrac.dto.UserRequestDto;
import com.example.authenticationPrac.dto.UserResponseDto;
import com.example.authenticationPrac.entity.User;
import com.example.authenticationPrac.repository.IUserRepository;
import com.example.authenticationPrac.service.IAuthService;

@CrossOrigin
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	@Autowired
	IAuthService authService;
	
	@Autowired
	IUserRepository userRepository;
	
	@PostMapping("/register")
	public ResponseEntity<LoginResponseDto> register(@RequestBody UserRequestDto userRequestDto)
	{
		LoginResponseDto loginResponseDto=authService.registerUser(userRequestDto);
		return new ResponseEntity<>(loginResponseDto,HttpStatus.CREATED);
	}
	
	
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginDto loginDto)
	{   
		User user=userRepository.findByUsername(loginDto.getUsername());
		if(user!=null) {
			LoginResponseDto loginResponseDto=authService.checkLogin(loginDto);
			if(user.isAccountLocked()==true)
			{
				return  new ResponseEntity<>(loginResponseDto.getData(),HttpStatus.OK);
			}
			else {
				return  new ResponseEntity<>(loginResponseDto,HttpStatus.OK);
			}
		}
		else {
			return  new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@PutMapping("/login/update")
	public ResponseEntity<LoginResponseDto> update(@RequestBody LoginDto loginDto)
	{
		LoginResponseDto loginResponseDto=authService.updateUser(loginDto);
		return  new ResponseEntity<>(loginResponseDto,HttpStatus.OK);
	}
	
	@PostMapping("/refresh")
	public ResponseEntity<LoginResponseDto> refresh(@RequestBody RefreshTokenDto refreshTokenDto)
	{
		LoginResponseDto loginResponseDto=authService.refreshToken(refreshTokenDto);
		return new ResponseEntity<>(loginResponseDto,HttpStatus.OK);
	}
}