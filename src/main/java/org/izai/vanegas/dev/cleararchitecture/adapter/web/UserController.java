package org.izai.vanegas.dev.cleararchitecture.adapter.web;

import lombok.extern.slf4j.Slf4j;
import org.izai.vanegas.dev.cleararchitecture.adapter.dto.UserRequest;
import org.izai.vanegas.dev.cleararchitecture.entity.User;
import org.izai.vanegas.dev.cleararchitecture.usecase.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@Slf4j
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@RequestBody UserRequest request){

        return userService.createUser(request.email(),request.name());
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id){
        return userService.findById(id);
    }

}
