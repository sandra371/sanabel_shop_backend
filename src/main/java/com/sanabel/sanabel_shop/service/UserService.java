package com.sanabel.sanabel_shop.service;

import com.sanabel.sanabel_shop.dto.UserDTO;
import com.sanabel.sanabel_shop.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    UserDTO createUser(UserDTO userDTO, String password);

    UserDTO getUserById(Long id);

    UserDTO getUserByEmail(String email);

    void deleteUser(Long id);

    User getUserByIdEntity(Long id);

    UserDTO login(String email, String password);
}