package org.izai.vanegas.dev.cleararchitecture.usecase;

import lombok.extern.slf4j.Slf4j;
import org.izai.vanegas.dev.cleararchitecture.entity.User;


@Slf4j
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String email, String name) {

        User user = new User(null,email,name);
        if(user.isValidEmail()){
            throw new IllegalArgumentException("Invalid email");
        }
        return userRepository.save(user);
    }

    public User findById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }



}
