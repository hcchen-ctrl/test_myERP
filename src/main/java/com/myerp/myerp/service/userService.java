package com.myerp.myerp.service;

import com.myerp.myerp.dto.userRegistrationDto;
import com.myerp.myerp.entity.userEntity;
import com.myerp.myerp.repository.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class userService {

    @Autowired
    private userRepository userRepository;

//    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    //註冊
    public userEntity registerUser(userRegistrationDto userRegistrationDto) {
        System.out.println(">>> 正在註冊使用者：" + userRegistrationDto.getEmail());
        userEntity user = new userEntity();
        user.setUsername(userRegistrationDto.getUsername());
        user.setEmail(userRegistrationDto.getEmail());
        user.setPassword(userRegistrationDto.getPassword());

        return userRepository.save(user);

    }

    // 檢查 email 是否已存在
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    // 檢查 username 是否已存在
    public boolean usernameExists(String username) {
        return userRepository.existsByUsername(username);
    }

    // 驗證密碼是否匹配
    public boolean passwordsMatch(String password, String confirmPassword) {
        return password.equals(confirmPassword);
    }

    // 根據 email 查詢用戶
    public Optional<userEntity> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    //登入
    public boolean login(String email,String password) {
        Optional<userEntity> userOpt =userRepository.findByEmail(email);
        if (userOpt.isPresent()){
            userEntity user = userOpt.get();
            return user.getPassword().equals(password); // 若之後有加密，這裡改成 BCrypt 驗證        }
        }
        return false;
    }
}
