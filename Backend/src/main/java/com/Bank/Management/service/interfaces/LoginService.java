package com.Bank.Management.service.interfaces;

import com.Bank.Management.entity.User;

public interface LoginService {

    User login(String username, String password);

}