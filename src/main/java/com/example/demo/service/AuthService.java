package com.example.demo.service;

import com.example.demo.dto.APIResponse;
import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
     private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public APIResponse<String> register(UserDto userDto){
         APIResponse<String> response = new APIResponse<>();
        if(userRepository.existsByUsername(userDto.getUsername())){
            response.setMessage("User already is exists by database");
            response.setStatus(500);
            response.setData("User registration failed");
            return response;
        }
        if(userRepository.existsByEmail(userDto.getEmail())){
            response.setMessage("email is already is exists by database");
            response.setStatus(500);
            response.setData("email registration failed");
            return response;
        }

        String encode = passwordEncoder.encode(userDto.getPassword());


        User user = new User();
        BeanUtils.copyProperties(userDto, user);
        user.setPassword(encode);
        user.setRole("ROLE_USER");

        User saveUser = userRepository.save(user);
        if(saveUser==null){
            response.setMessage(" User invalid register");
            response.setStatus(401);
            response.setData("User registration failed");
            return response;
        }

        response.setMessage(" User succesfully register");
        response.setStatus(201);
        response.setData("User created");
        return response;
    }

}
