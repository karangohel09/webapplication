package com.karan.demo.dto;


import com.karan.demo.model.Address;
import com.karan.demo.model.Profile;
import com.karan.demo.model.Role;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserDTO {
    private String email;
    private String password;
    private List<Address> addresses;
    private Profile profile;
    private List<Role> role;
}
