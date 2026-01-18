package net.backend.billing.service.impl;

import java.util.List;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import net.backend.billing.dto.UserDto;
import net.backend.billing.entity.User;
import net.backend.billing.exception.ResourceNotFoundException;
import net.backend.billing.mapper.UserMapper;
import net.backend.billing.repository.UserRepository;
import net.backend.billing.service.UserService;

@Slf4j
@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    @Override
    public UserDto createUser(UserDto userDto) {

        User user = UserMapper.mapToUserEntity(userDto);
        User savedUser = userRepository.save(user);

        return UserMapper.mapToUserDto(savedUser);
    }

    @Override
    public UserDto getUserbyId(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with the Id not found in the system !!"));

        return UserMapper.mapToUserDto(user);
    }

    @Override
    public List<UserDto> getAllUSer() {

        List<User> users = userRepository.findAll();

        return users.stream().map(user -> UserMapper.mapToUserDto(user)).toList();

    }

    @Override
    public UserDto updateUserById(Long userId, UserDto userDto) {

        log.info("DTO email={}, name={}, password={}",
                userDto.getEmail(),
                userDto.getName(),
                userDto.getPasswordHash());

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found!!"));

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPasswordHash(userDto.getPasswordHash());

        User updatedUser = userRepository.save(user);
        return UserMapper.mapToUserDto(updatedUser);
    }

    @Override
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("No User found or Deleted already"));

        if (user != null) {
            userRepository.deleteById(userId);
        }
    }
}
