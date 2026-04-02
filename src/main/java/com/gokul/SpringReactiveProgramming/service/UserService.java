package com.gokul.SpringReactiveProgramming.service;

import com.gokul.SpringReactiveProgramming.DTO.UserDTO;
import com.gokul.SpringReactiveProgramming.mapper.UserMapper;
import com.gokul.SpringReactiveProgramming.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public Flux<UserDTO> getAllUsers(){
        return userRepository.findAll().map(userMapper::toDTO);
    }
    public Mono<UserDTO> getUserById(int id){
        return userRepository.findById(id).map(userMapper::toDTO);
    }
}
