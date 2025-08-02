package org.izai.vanegas.dev.cleararchitecture.config;

import org.izai.vanegas.dev.cleararchitecture.adapter.persistence.JpaUserRepository;
import org.izai.vanegas.dev.cleararchitecture.adapter.persistence.SpringDataUserRepository;
import org.izai.vanegas.dev.cleararchitecture.usecase.UserRepository;
import org.izai.vanegas.dev.cleararchitecture.usecase.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public UserService userService(UserRepository userRepository){
        return new UserService(userRepository);
    }

    @Bean
    public UserRepository userRepository(SpringDataUserRepository springDataUserRepository){
        return new JpaUserRepository(springDataUserRepository);
    }

}
