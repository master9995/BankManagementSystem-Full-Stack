package com.Bank.Management.service.implementations;

import com.Bank.Management.entity.User;
import com.Bank.Management.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public DatabaseUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        int permissions = user.getPermissions();

        if (permissions == -1) {
            authorities.add(new SimpleGrantedAuthority("ALL"));
        } else {
            addPermission(authorities, permissions, 1, "LIST_CLIENTS");
            addPermission(authorities, permissions, 2, "ADD_CLIENT");
            addPermission(authorities, permissions, 4, "DELETE_CLIENT");
            addPermission(authorities, permissions, 8, "UPDATE_CLIENT");
            addPermission(authorities, permissions, 16, "FIND_CLIENT");
            addPermission(authorities, permissions, 32, "TRANSACTIONS");
            addPermission(authorities, permissions, 64, "MANAGE_USERS");
            addPermission(authorities, permissions, 128, "LOGIN_LOG");
        }

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities(authorities)
                .build();
    }

    private void addPermission(
            List<SimpleGrantedAuthority> authorities,
            int permissions,
            int bit,
            String authority) {

        if ((permissions & bit) == bit) {
            authorities.add(new SimpleGrantedAuthority(authority));
        }
    }
}