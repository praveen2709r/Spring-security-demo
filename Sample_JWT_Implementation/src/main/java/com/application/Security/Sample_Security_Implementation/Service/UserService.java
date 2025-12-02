package com.application.Security.Sample_Security_Implementation.Service;

import com.application.Security.Sample_Security_Implementation.Entity.User;
import com.application.Security.Sample_Security_Implementation.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserRepository userRepository;
    public UserService(BCryptPasswordEncoder bCryptPasswordEncoder, UserRepository userRepository) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userRepository = userRepository;
    }
    @Transactional
    public void save(User user) {
        user.setPassword(
                bCryptPasswordEncoder.encode(user.getPassword())
        );
        userRepository.save(user);
    }
}
