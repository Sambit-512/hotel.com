package com.Hotel.Service;

import java.io.UnsupportedEncodingException;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import jakarta.annotation.PostConstruct;

@Service
public class JwtService {

	@Value("${jwt.algorithms.key}")
	private String algorithmKey;
	
	@Value("${jwt.issuer}")
	private String issuer;
	
	@Value("${jwt.expiry.duration}")
	private int expiry;
	
	private Algorithm algorithm;
	
	 @PostConstruct
	    public  void postConstruct() throws UnsupportedEncodingException {
	          algorithm = Algorithm.HMAC256(algorithmKey);
	    }
	
	 public String generateToken(String username) {
		 return JWT.create()
				 .withClaim("name", username)
	              .withExpiresAt(new Date(System.currentTimeMillis() + expiry))
	              .withIssuer(issuer)
	              .sign(algorithm);
		 
	 }
	
	
}
