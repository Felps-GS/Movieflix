package com.movieflix.service;

import com.movieflix.entity.User;
import com.movieflix.exception.ExistingNameOrEmailException;
import com.movieflix.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void verifyEmail(String email){
        Optional<UserDetails> byEmail = userRepository.findByEmail(email);
        if (byEmail.isPresent()){
            throw new ExistingNameOrEmailException("Já existe uma conta com esse email");
        }
    }


    public User saveUser(User user){
        this.verifyEmail(user.getEmail());
        String password = user.getPassword();
        user.setPassword(passwordEncoder.encode(password));
        return userRepository.save(user);

    }


}
