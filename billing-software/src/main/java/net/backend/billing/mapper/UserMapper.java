package net.backend.billing.mapper;

import net.backend.billing.dto.UserDto;
import net.backend.billing.entity.User;

public class UserMapper {
    
    public static User mapToUserEntity(UserDto userDto){
        return new User(
            userDto.getUserId(), 
            userDto.getName(), 
            userDto.getEmail(),
            userDto.getPasswordHash(),
            null);
    }

    public static UserDto mapToUserDto(User user){
        return new UserDto(
            user.getUserId(),
            user.getName(), 
            user.getEmail(),
            user.getPasswordHash()
        );
    }
}

/*
{

    public static User mapToUserEntity(UserDto dto){
        return new User(
            dto.getUserId(), 
            dto.getName(), 
            dto.getEmail(), 
            dto.getPasswordHash()
        );
    }

    public static UserDto mapToUserDto(User entity){
        return new UserDto(
            entity.getUserId(), 
            entity.getName(), 
            entity.getEmail(), 
            entity.getPasswordHash()
        );
    }
}
*/