package com.example.SCS_MMS.Service;

import org.springframework.stereotype.Service;

import com.example.SCS_MMS.DAO.UsersDAO;

@Service
public class UsersService {
    final private UsersDAO usersDao;

    public UsersService(UsersDAO usersDao) {
        this.usersDao = usersDao;
    }
    
}
