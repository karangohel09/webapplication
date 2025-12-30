package com.karan.demo.service.implementation;

import com.karan.demo.dto.UserDTO;
import com.karan.demo.exception.UserNotFoundException;
import com.karan.demo.mapper.UserMapper;
import com.karan.demo.model.User;
import com.karan.demo.repo.UserRepo;
import com.karan.demo.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserImpl implements UserService {
    private final UserRepo repo;

    public UserImpl(UserRepo repo) {
        this.repo = repo;
    }

    @Override
    public List<UserDTO> getAllUser() {
        return repo.findAll()
                .stream()
                .map(UserMapper::todto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO createUser(UserDTO dto) {
        User user1 = UserMapper.toentity(dto);
        user1.setAddress(dto.getAddresses());
        user1.setProfile(dto.getProfile());
        user1.setRoles(dto.getRole());
        User savedUser = repo.save(user1);
        return UserMapper.todto(savedUser);
    }

    @Override
    public UserDTO getUserByID(Long id) {
        User user = repo
                .findById(id)
                .orElseThrow(()->new UserNotFoundException("User not found with id"+id));
        return UserMapper.todto(user);
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {
        User user1 = repo
                .findById(id)
                .orElseThrow(()->new UserNotFoundException("user not found with id"+id));
        User user2 = UserMapper.toentity(dto);
        user1.setEmail(dto.getEmail());
        user1.setPassword(dto.getPassword());
        User savedUser = repo.save(user1);
        return UserMapper.todto(savedUser);
    }

    @Override
    public void deleteUser(Long id) {
        repo.deleteById(id);
    }
}
