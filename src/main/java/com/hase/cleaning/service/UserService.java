package com.hase.cleaning.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hase.cleaning.dto.UserCreateForm;
import com.hase.cleaning.dto.UserEditForm;
import com.hase.cleaning.entity.User;
import com.hase.cleaning.entity.User.Role;
import com.hase.cleaning.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;
    

    public boolean existsByUsername(String username) {
        return repo.existsByUsername(username);
    }
    
    public User findById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public List<User> findAll() {
        return repo.findAll();
    }

    public List<User> findByRole(Role role) {
        return repo.findByRole(role);
    }    

    public User save(User user) {
        user.setRole(Role.USER); // ★ 固定
    	user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repo.save(user);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
    
    public void create(UserCreateForm form) {
        User user = new User();

        user.setUsername(form.getUsername());
        user.setEmail(form.getEmail());
        user.setClientName(form.getClientName());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setRole(Role.USER);

        repo.save(user);
    }

    public void edit(Long id, UserEditForm form) {

        User user = repo.findById(id)
            .orElseThrow();

        user.setEmail(form.getEmail());
        user.setClientName(form.getClientName());
        if (form.getPassword() != null && !form.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(form.getPassword()));
        }

        repo.save(user);
    }
    
    

}