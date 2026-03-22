package com.sanabel.sanabel_shop.service;

import com.sanabel.sanabel_shop.dto.FavoriteDTO;
import java.util.List;

public interface FavoriteService {

    FavoriteDTO addFavorite(Long userId, Long productId);

    void removeFavorite(Long userId, Long productId);

    List<FavoriteDTO> getFavoritesByUserId(Long userId);
}