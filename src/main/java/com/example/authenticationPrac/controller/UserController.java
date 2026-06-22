package com.example.authenticationPrac.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.authenticationPrac.dto.UserRequestDto;
import com.example.authenticationPrac.dto.UserResponseDto;
import com.example.authenticationPrac.service.IUserService;

@RestController
@RequestMapping("/api/user")
public class UserController {
	@Autowired
	IUserService userService;
	
	@GetMapping
	public List<UserResponseDto> getAll()
	{
		List<UserResponseDto> userDto=userService.getAllUser();
		return userDto;
	}
	
	@GetMapping("/{id}")
	public UserResponseDto find(@PathVariable Long id)
	{
		return userService.getById(id);
	}
	
	@DeleteMapping("delete/{id}")
	public boolean delete(@PathVariable Long id)
	{
		userService.deleteUser(id);
		return true;
	}
}
