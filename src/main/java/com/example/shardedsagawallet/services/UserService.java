package com.example.shardedsagawallet.services;

import com.example.shardedsagawallet.entities.User;
import com.example.shardedsagawallet.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(User user){
        log.info("Creating userL {}", user.getEmail());
        User newUser =userRepository.save(user);
        log.info("User created with id {} in database shardwallet{}", newUser.getId(), (newUser.getId() %2 +1));
        return newUser;
    }
}
