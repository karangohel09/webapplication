package com.karan.demo.controller;

import com.karan.demo.dto.UserDTO;
import com.karan.demo.model.User;
import com.karan.demo.service.UserService;
import com.karan.demo.service.implementation.UserImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;

    public UserController(UserImpl service) {
        this.service = service;
    }
    @GetMapping("")
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        List<UserDTO> users = service.getAllUser();
        return ResponseEntity.status(HttpStatus.OK).body(users);
    }
    @PostMapping("")
    public  ResponseEntity<UserDTO> createNewUser(@RequestBody UserDTO dto){
        UserDTO createUser = service.createUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createUser);
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserByID(@PathVariable Long id){
        UserDTO user = service.getUserByID(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(user);
    }
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id,@RequestBody UserDTO dto){
         UserDTO updateUser = service.updateUser(id,dto);
         return ResponseEntity.status(HttpStatus.OK).body(updateUser);
    }
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        service.deleteUser(id);
    }
}
