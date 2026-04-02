package com.gokul.SpringReactiveProgramming.controller;

import com.gokul.SpringReactiveProgramming.DTO.UserDTO;
import com.gokul.SpringReactiveProgramming.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class Controller {
    private static final String USER_PATH="/api/user";
    private static final String BEER_PATH_ID=USER_PATH+"/{UserId}";
    private final UserService userService;

    @GetMapping(USER_PATH)
    public Flux<UserDTO> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping(BEER_PATH_ID)
    public Mono<UserDTO> getUserById(@PathVariable("UserId") Integer UserId){
        return userService.getUserById(UserId);
    }
}
