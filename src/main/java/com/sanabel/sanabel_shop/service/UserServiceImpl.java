package com.sanabel.sanabel_shop.service;

import com.sanabel.sanabel_shop.dto.UserDTO;
import com.sanabel.sanabel_shop.exception.BadRequestException;
import com.sanabel.sanabel_shop.exception.UserNotFoundException;
import com.sanabel.sanabel_shop.model.Role;
import com.sanabel.sanabel_shop.model.User;
import com.sanabel.sanabel_shop.repository.UserRepository;
import com.sanabel.sanabel_shop.repository.mapper.UserMapper;
import com.sanabel.sanabel_shop.security.JwtUtil;
import com.sanabel.sanabel_shop.util.ValidationUtils;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           UserMapper userMapper,
                           JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public UserDTO createUser(UserDTO userDTO, String password) {

        ValidationUtils.validateNotBlank(password, "Password");
        ValidationUtils.validateEmail(userDTO.getEmail());

        if (userRepository.findByEmail(userDTO.getEmail()).isPresent()) {
            throw new BadRequestException("Email already exists");
        }

        User user = userMapper.toEntity(userDTO, passwordEncoder.encode(password));

        user.setRole(Role.ROLE_USER);

        User saved = userRepository.save(user);

        return userMapper.toDTO(saved);
    }

    @Override
    public UserDTO getUserById(Long id) {
        ValidationUtils.validateId(id, "User ID");

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        return userMapper.toDTO(user);
    }

    @Override
    public UserDTO getUserByEmail(String email) {
        ValidationUtils.validateNotBlank(email, "Email");
        ValidationUtils.validateEmail(email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));

        return userMapper.toDTO(user);
    }

    @Override
    public void deleteUser(Long id) {
        ValidationUtils.validateId(id, "User ID");

        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }

        userRepository.deleteById(id);
    }

    @Override
    public User getUserByIdEntity(Long id) {
        ValidationUtils.validateId(id, "User ID");

        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Override
    public UserDTO login(String email, String password) {

        ValidationUtils.validateNotBlank(email, "Email");
        ValidationUtils.validateNotBlank(password, "Password");

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("Invalid credentials"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new BadRequestException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        UserDTO dto = userMapper.toDTO(user);
        dto.setToken(token);

        return dto;
    }
}