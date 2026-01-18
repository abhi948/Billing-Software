package net.backend.billing.service;

import java.util.List;

import net.backend.billing.dto.UserDto;

public interface UserService {
    UserDto createUser(UserDto userDto);

    UserDto getUserbyId(Long id);

    List<UserDto> getAllUSer();

    UserDto updateUserById(Long id, UserDto updateUser);

    void deleteUser(Long id);
}
