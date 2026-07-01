package com.antiragging.serviceimpl;

import com.antiragging.config.JwtUtil;
import com.antiragging.dto.LoginDto;
import com.antiragging.dto.LoginResponse;
import com.antiragging.dto.UserDto;
import com.antiragging.entity.User;
import com.antiragging.repository.UserRepository;
import com.antiragging.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.context.annotation.Bean;

@Service
public class UserServiceImpl implements UserService {

	
		

    @Autowired
    private UserRepository repo;
	
	
		@Autowired
		private PasswordEncoder passwordEncoder;

		@Override
		public UserDto register(UserDto dto) {

		    User u = new User();
		    u.setName(dto.getName());
		    u.setEmail(dto.getEmail());

		 
		    u.setPassword(passwordEncoder.encode(dto.getPassword()));
		    u.setRole("USER");
		    repo.save(u);

		    return dto;
		}

		@Autowired
		private JwtUtil jwtUtil;

		@Override
		public LoginResponse login(LoginDto dto) {

		    User user = repo.findByEmail(dto.getEmail())
		            .orElseThrow(() -> new RuntimeException("User not found"));

		    if (passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
		        String token = jwtUtil.generateToken(user.getEmail());

		        return new LoginResponse(token, user.getRole());
		    }

		    throw new RuntimeException("Invalid credentials");
		}
		
	}
	
    