package com.megamart.dto;

import com.megamart.entity.Role;
import lombok.Data;

@Data
public class UserDTO {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private Role role;
}
