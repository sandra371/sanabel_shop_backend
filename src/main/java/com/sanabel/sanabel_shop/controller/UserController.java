package com.sanabel.sanabel_shop.controller;

import com.sanabel.sanabel_shop.dto.AuthResponseDTO;
import com.sanabel.sanabel_shop.dto.UserDTO;
import com.sanabel.sanabel_shop.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sanabel.sanabel_shop.security.JwtUtil;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public UserController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping
    public ResponseEntity<AuthResponseDTO> register(@RequestBody @Valid UserDTO dto) {

        UserDTO user = userService.createUser(dto, dto.getPassword());

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole()
        );

        return ResponseEntity.status(201)
                .body(new AuthResponseDTO(token, user));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody UserDTO dto) {

        UserDTO user = userService.login(dto.getEmail(), dto.getPassword());

        return ResponseEntity.ok(
                new AuthResponseDTO(user.getToken(), user)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}