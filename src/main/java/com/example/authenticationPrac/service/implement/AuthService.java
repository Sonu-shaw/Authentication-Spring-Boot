package com.example.authenticationPrac.service.implement;

import java.util.Date;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.example.authenticationPrac.dto.LoginDto;
import com.example.authenticationPrac.dto.LoginResponseDto;
import com.example.authenticationPrac.dto.RefreshTokenDto;
import com.example.authenticationPrac.dto.UserRequestDto;
import com.example.authenticationPrac.dto.UserResponseDto;
import com.example.authenticationPrac.entity.User;
import com.example.authenticationPrac.repository.IUserRepository;
import com.example.authenticationPrac.security.JwtService;
import com.example.authenticationPrac.service.IAuthService;
//import com.example.authenticationPrac.service.IAuthService;

@Service
public class AuthService implements IAuthService{
	
	@Autowired
	ModelMapper mapper;
	
	@Autowired
	IUserRepository userRepository;
	
	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JwtService jwtService;
	
	@Autowired
	LoginResponseDto loginResponseDto;
	
	@Autowired
	LoginDto loginDto;

	
	@Override
	public LoginResponseDto registerUser(UserRequestDto userRequestDto) {
		
		userRequestDto.setPassword(bCryptPasswordEncoder.encode(userRequestDto.getPassword()));
		User user=mapper.map(userRequestDto, User.class);
		user.set_login(true);
		user.setCreatedAt(new Date());
		user.setLastLogin(new Date());
		user.setAccountLocked(false);
		user.setCheckLogin(0);
		userRepository.save(user);
//		LoginDto loginDto =new LoginDto();
//		loginDto.setUsername(userRequestDto.getUsername());
//		loginDto.setPassword(userRequestDto.getPassword());
//		loginResponseDto=checkLogin(loginDto);
		String token=jwtService.generateToken(loginDto.getUsername());
		loginResponseDto.setToken(token);
		String refreshToken=jwtService.generateRefreshToken(loginDto.getUsername());
		loginResponseDto.setRefreshToken(refreshToken);
		loginResponseDto.setData(mapper.map(user,UserResponseDto.class));
		return loginResponseDto;
	}

	@Override
	public LoginResponseDto checkLogin(LoginDto loginDto) {
		User user=userRepository.findByUsername(loginDto.getUsername());

		try {
		Authentication authentication=authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword())
				);

		if(authentication.isAuthenticated() && user.getAccountLockedAt()==null)
		{
			
			String token=jwtService.generateToken(loginDto.getUsername());
			loginResponseDto.setToken(token);
			String refreshToken=jwtService.generateRefreshToken(loginDto.getUsername());
			loginResponseDto.setRefreshToken(refreshToken);
			user.setAccountLocked(false);
			user.setCheckLogin(0);
			user.setAccountLockedAt(null);
			user.set_login(true);
			user.setLastLogin(new Date());
			userRepository.save(user);
			
			loginResponseDto.setData(mapper.map(user,UserResponseDto.class));
			return loginResponseDto;
		}
		if(user.isAccountLocked()==true)
		{
			loginResponseDto.setToken(null);
			loginResponseDto.setRefreshToken(null);
			loginResponseDto.setData(mapper.map(user,UserResponseDto.class));
			return loginResponseDto;
		}

		}
		catch (BadCredentialsException e){
			user.setCheckLogin(user.getCheckLogin()+1);
			user.set_login(false);
			userRepository.save(user);
			if(user.getCheckLogin()>=3 && user.isAccountLocked() == false) {
				lockUser(loginDto.getUsername());
			}
//			return "hello";
//			Authentication authentication=authenticationManager.authenticate(
//					new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword())
//				);
			loginResponseDto.setToken(null);
			loginResponseDto.setRefreshToken(null);
			loginResponseDto.setData(mapper.map(user,UserResponseDto.class));
			return loginResponseDto;
		}
		throw new UsernameNotFoundException("User not found");
			
	}

	@Override
	public LoginResponseDto updateUser(LoginDto loginDto) {
		User user=userRepository.findByUsername(loginDto.getUsername());
		if(user.is_login()==true)
		{
			user.setPassword(bCryptPasswordEncoder.encode(loginDto.getPassword()));
			userRepository.save(user);
			loginResponseDto.setData(mapper.map(user, UserResponseDto.class));
			return loginResponseDto;
		}
		throw new UsernameNotFoundException("User not found");
	}
	
	@Override
	public LoginResponseDto refreshToken(RefreshTokenDto refreshTokenDto)
	{
		String username = jwtService.extractUsername(refreshTokenDto.getRefreshToken());
        var user = userRepository.findByUsername(username);
        if (jwtService.validateToken2(refreshTokenDto.getRefreshToken(), username)) {
            String token = jwtService.generateToken(username);
            String refreshToken = jwtService.generateRefreshToken(user.getUsername());
            loginResponseDto.setToken(token);
            loginResponseDto.setRefreshToken(refreshToken);
            loginResponseDto.setData(mapper.map(user, UserResponseDto.class));
            return loginResponseDto;
        }
        return null;

	}
	
	@Override
	public void lockUser(String username) {
	    User user = userRepository.findByUsername(username);
	    user.setAccountLocked(true);
	    user.setAccountLockedAt(new Date(System.currentTimeMillis() + 30 * 1000));
	    userRepository.save(user);
	  }
	  
//	@Override
//	  public boolean isUserLocked(String username) {
//	    User user = userRepository.findByUsername(username);
//	    return user.getAccountLockedAt() != null && user.getAccountLockedAt().after(new Date());
//	  }

	
}