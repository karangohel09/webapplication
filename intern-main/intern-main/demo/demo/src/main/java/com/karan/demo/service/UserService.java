package com.karan.demo.service;

import com.karan.demo.dto.UserDTO;
import com.karan.demo.model.User;

import java.util.List;

public interface UserService {
    List<UserDTO> getAllUser();
    UserDTO createUser(UserDTO dto);
    UserDTO getUserByID(Long id);
    UserDTO updateUser(Long id , UserDTO dto);
    void deleteUser(Long id);
}
