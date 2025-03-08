package com.Hotel.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Hotel.PayLoad.JwtToken;
import com.Hotel.PayLoad.LoginDto;
import com.Hotel.PayLoad.UserDto;
import com.Hotel.Service.UserService;

@RestController
@RequestMapping("api/User/")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/user/sign-up")
	public ResponseEntity<UserDto> CreateUser
	(@RequestBody UserDto userDto){
		 UserDto userDto1 = userService.addUser(userDto);
		 return new ResponseEntity<>(userDto1 ,HttpStatus.CREATED);
		
	}
	@PostMapping("/verifyLogin")
	public ResponseEntity<?> VerifyLogin(@RequestBody LoginDto loginDto){
		 String token = userService.verifylogin(loginDto);
		  JwtToken jwtToken = new JwtToken();
		  jwtToken.setToken(token);
		  jwtToken.setTokenType("JWT");
		 if (token != null) {
	            return new ResponseEntity<>(jwtToken, HttpStatus.OK);
	        } else {
	            return new ResponseEntity<>("Invalid Token", HttpStatus.NOT_FOUND);
	        }
	
	}

}
