package com.sanabel.sanabel_shop.controller;

import com.sanabel.sanabel_shop.dto.FavoriteDTO;
import com.sanabel.sanabel_shop.service.FavoriteService;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favorites")
@CrossOrigin(origins = "*")
public class FavoriteController {

    private final FavoriteService favoriteService;

    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<FavoriteDTO>> getUserFavorites(@PathVariable Long userId) {
        return ResponseEntity.ok(favoriteService.getFavoritesByUserId(userId));
    }

    @PostMapping
    public ResponseEntity<FavoriteDTO> add(@RequestParam Long userId,
                                           @RequestParam Long productId) {
        return ResponseEntity.status(201)
                .body(favoriteService.addFavorite(userId, productId));
    }

    @DeleteMapping
    public ResponseEntity<Void> remove(@RequestParam Long userId,
                                       @RequestParam Long productId) {
        favoriteService.removeFavorite(userId, productId);
        return ResponseEntity.noContent().build();
    }
}