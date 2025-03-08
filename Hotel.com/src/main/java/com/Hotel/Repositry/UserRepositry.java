package com.Hotel.Repositry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Hotel.Domain.User;

public interface UserRepositry extends JpaRepository<User, Long> {
	Optional<User>findByUsername(String name);
	Optional<User>findByEmail(String email);
	Optional<User>findByMobile(String mobile);
	

}
