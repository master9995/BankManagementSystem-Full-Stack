package com.Bank.Management.service.interfaces;

import com.Bank.Management.entity.User;
import java.util.List;

public interface UserService {
    User createUser(User user, Long personId);
    User getUserById(Long id);
    List<User> getAllUsers();
    User updateUser(Long id, User user);
    void deleteUser(Long id);
}
