package com.example.SCS_MMS.DAO;

import org.springframework.stereotype.Component;

import com.example.SCS_MMS.Repository.UsersRepository;

@Component
public class UsersDAO {
    final private UsersRepository userRepository;

    public UsersDAO(UsersRepository userRepository) {
        this.userRepository = userRepository;
    }
    
}
