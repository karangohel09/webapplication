package com.karan.demo.mapper;

import com.karan.demo.dto.UserDTO;
import com.karan.demo.model.User;

public class UserMapper {
    public static UserDTO todto(User user){
        UserDTO dto = new UserDTO();
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setAddresses(user.getAddress());
        dto.setProfile(user.getProfile());
        dto.setRole(user.getRoles());
        return dto;
    }
    public static User toentity(UserDTO dto){
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setAddress(dto.getAddresses());
        user.setProfile(dto.getProfile());
        user.setRoles(dto.getRole());
        return user;
    }
}
