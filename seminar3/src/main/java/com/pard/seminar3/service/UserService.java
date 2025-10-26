package com.pard.seminar3.service;

import com.pard.seminar3.dto.UserDto;
import com.pard.seminar3.entity.User;
import com.pard.seminar3.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
@RequiredArgsConstructor

public class UserService {
    private final UserRepository userRepository;

    public void save(UserDto userDto) {
        User user = User.builder()
                .email(userDto.getEmail())
                .password(userDto.getPassword())
                .build();
        userRepository.save(user);
    }

    public UserDto read(Long userId){
        User user = userRepository.findById(userId).get();

        return UserDto.builder()
                .email(user.getEmail())
                .password(user.getPassword())
                .build();
    }

    public Long getUserNum(String email){
        User user = userRepository.findByEmail(email);
        return user.getUserId();
    }

    public List<UserDto> readAll(){
        List<User> users = userRepository.findAll();
        List<UserDto> userDtos = users.stream()
                .map(user -> UserDto.builder()
                        .email(user.getPassword())
                        .password(user.getPassword())
                        .build()).toList();
        return userDtos;
    }

    @Transactional
    public void update(Long userId, UserDto userDto){
        User user = userRepository.findById(userId).get();
        user.updateEmail(userDto.getEmail());
        user.updatePassword(userDto.getPassword());
        userRepository.save(user);
    }
}
