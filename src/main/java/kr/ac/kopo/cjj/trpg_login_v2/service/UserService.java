package kr.ac.kopo.cjj.trpg_login_v2.service;

import jakarta.transaction.Transactional;
import kr.ac.kopo.cjj.trpg_login_v2.entity.User;
import kr.ac.kopo.cjj.trpg_login_v2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.Optional;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public User register(String username, String rawPassword, String email) {
        String hash = passwordEncoder.encode(rawPassword);
        User user = User.builder()
                .username(username)
                .passwordHash(hash)
                .email(email)
                .build();
        return userRepository.save(user);
    }


    public Optional<User> findByUsername(String username) { return userRepository.findByUsername(username); }
    public Optional<User> findByEmail(String email) { return userRepository.findByEmail(email); }


    @Transactional
    public boolean changePasswordByEmail(String email, String newRawPassword) {
        Optional<User> opt = userRepository.findByEmail(email);
        System.out.printf("UserService.changePasswordByEmail: email=%s, newRawPassword=%s, userExists=%b%n", email, newRawPassword, opt.isPresent());
        if(opt.isPresent()) {
            User user = opt.get();
            user.setPasswordHash(passwordEncoder.encode(newRawPassword));
            userRepository.save(user); // 명시적으로 저장
            return true;
        }
        return false;
    }

    @Transactional
    public boolean changePasswordByUsername(String username, String newRawPassword) {
        System.out.printf("UserService.changePasswordByUsername: username=%s, newRawPassword=%s%n", username, newRawPassword);
        return userRepository.findByUsername(username).map(u -> {
            u.setPasswordHash(passwordEncoder.encode(newRawPassword));
            userRepository.save(u); // 명시적으로 저장
            return true;
        }).orElse(false);
    }

}