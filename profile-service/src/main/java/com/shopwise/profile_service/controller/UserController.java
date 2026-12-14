package com.shopwise.profile_service.controller;

import com.shopwise.profile_service.dto.AuthResponseDto;
import com.shopwise.profile_service.dto.UserReqDto;
import com.shopwise.profile_service.dto.UserResDto;
import com.shopwise.profile_service.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("profile")
public class UserController {

    private final UserServiceImpl userService;

    @Autowired
    public UserController(UserServiceImpl userService){
        this.userService = userService;
    }


    @GetMapping("message")
    public String getResponse(){
        return "Response from profile service";
    }

    @PostMapping("register")
    public ResponseEntity<AuthResponseDto> userRegister(@RequestBody UserReqDto request){
        return ResponseEntity.ok(userService.register(request));
    }

    @GetMapping("getUser/{username}")
    public UserResDto getUserByUsername(@PathVariable String username){
        return userService.findByUsername(username);
    }

}
