package com.example.authenticationPrac.service.implement;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

//import com.example.authenticationPrac.dto.UserRequestDto;
import com.example.authenticationPrac.dto.UserResponseDto;
import com.example.authenticationPrac.entity.User;
import com.example.authenticationPrac.repository.IUserRepository;
import com.example.authenticationPrac.security.UserSingleton;
import com.example.authenticationPrac.service.IUserService;

@Service
public class UserService implements IUserService{
	@Autowired
	IUserRepository userRepository;
	
	@Autowired
	ModelMapper mapper;
	
//	@Override
//	public UserDetailsService userDetailsService(){
//		
//		return new UserDetailsService(){
//				@Override
//				public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
//			return  userRepository.findByUsername(username);
//		}
//		};
//	}
	
	@Override
	public List<UserResponseDto> getAllUser()
	{
		List<User> users=userRepository.findAll();
		List<UserResponseDto> userDto=users.stream().map(user -> mapper.map(user, UserResponseDto.class)).toList();
		
		return userDto;
	}
	
	@Override
	public UserResponseDto getById(Long id)
	{
		User user=userRepository.findById(id).get();
		return mapper.map(user, UserResponseDto.class);
	}
	
	@Override
	public boolean deleteUser(Long id)
	{
		userRepository.deleteById(id);
		return true;
	}
}
