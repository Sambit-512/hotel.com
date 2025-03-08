package com.Hotel.Service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import com.Hotel.Domain.User;
import com.Hotel.PayLoad.LoginDto;
import com.Hotel.PayLoad.UserDto;
import com.Hotel.Repositry.UserRepositry;

@Service
public class UserService {
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private ModelMapper modelMapper;
      
	@Autowired
	 private UserRepositry userRepositry;
	
	UserDto mapToDto(User user){
	UserDto userDto=	modelMapper.map(user ,UserDto.class);
		return userDto;
	}
	User mapToEntity(UserDto userDto){
		User user=	modelMapper.map(userDto ,User.class);
			return user;
		}

	public UserDto addUser(UserDto userDto) {
		  User user = mapToEntity(userDto);
		  Optional<User> byUsername = userRepositry.findByUsername(user.getName());
		  if (byUsername.isPresent()) {
			  throw new RuntimeException("Username  is already present");
			
		}
		  Optional<User> byEmail = userRepositry.findByEmail(user.getEmail());
		  if (byEmail.isPresent()) {
			  throw new RuntimeException("Email  is already present");
			
		}
		  Optional<User> byMobile = userRepositry.findByMobile(user.getMobile());
		  if (byMobile.isPresent()) {
			  throw new RuntimeException("Mobile  is already present");
			
		}
		user.setPassword(BCrypt.hashpw(user.getPassword(),BCrypt.gensalt(10)));
	User saved = userRepositry.save(user);
		     UserDto userDto1 = mapToDto(saved);
		return userDto1;
	}
	public String verifylogin(LoginDto loginDto) {
		// TODO Auto-generated method stub
		
		Optional<User> byUsername = userRepositry.findByUsername(loginDto.getUsername());
		if (byUsername.isPresent()) {
			
			User user = byUsername.get();
			
			if (BCrypt.checkpw(loginDto.getPassword(), user.getPassword())) {
				     String token = jwtService.generateToken(user.getUsername());
			        return token;
			}
		}else {
			return null;
		}
		return null;
		
	}
	
	
}
