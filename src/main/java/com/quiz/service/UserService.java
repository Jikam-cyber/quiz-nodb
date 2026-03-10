package com.quiz.service;

import com.quiz.data.DataStore;
import com.quiz.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {

    @Autowired private DataStore store;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = store.findUserByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé: " + email));
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }

    public User inscrire(User user) {
        if (store.emailExists(user.getEmail()))
            throw new RuntimeException("Cet email est déjà utilisé !");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");
        return store.saveUser(user);
    }

    public Optional<User> findByEmail(String email) { return store.findUserByEmail(email); }
    public Optional<User> findById(Long id)         { return store.findUserById(id); }
    public List<User>     findAll()                 { return store.getUsers(); }
    public void           delete(Long id)           { store.deleteUser(id); }
}
