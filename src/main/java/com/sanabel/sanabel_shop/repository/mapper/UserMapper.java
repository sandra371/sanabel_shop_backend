package com.sanabel.sanabel_shop.repository.mapper;

import com.sanabel.sanabel_shop.dto.UserDTO;
import com.sanabel.sanabel_shop.model.Role;
import com.sanabel.sanabel_shop.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTO toDTO(User user) {
        if (user == null) return null;
        return new UserDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhone(),
                user.getCountry(),
                user.getCity(),
                null,
                user.getRole().name(),
                null
        );
    }


    public User toEntity(UserDTO dto, String password) {
        if (dto == null) return null;
        User user = new User();
        if(dto.getId() != null) user.setId(dto.getId());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setCountry(dto.getCountry());
        user.setCity(dto.getCity());

        if(password != null) user.setPassword(password);

        if (dto.getRole() != null) user.setRole(Role.valueOf(dto.getRole()));

        return user;
    }
}