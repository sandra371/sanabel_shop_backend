package com.sanabel.sanabel_shop.service;

import com.sanabel.sanabel_shop.dto.FavoriteDTO;
import com.sanabel.sanabel_shop.exception.FavoriteAlreadyExistsException;
import com.sanabel.sanabel_shop.exception.FavoriteNotFoundException;
import com.sanabel.sanabel_shop.model.Favorite;
import com.sanabel.sanabel_shop.model.Product;
import com.sanabel.sanabel_shop.model.User;
import com.sanabel.sanabel_shop.repository.FavoriteRepository;
import com.sanabel.sanabel_shop.repository.mapper.FavoriteMapper;
import com.sanabel.sanabel_shop.util.ValidationUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final FavoriteMapper favoriteMapper;
    private final UserService userService;
    private final ProductService productService;

    public FavoriteServiceImpl(FavoriteRepository favoriteRepository,
                               FavoriteMapper favoriteMapper,
                               UserService userService,
                               ProductService productService) {
        this.favoriteRepository = favoriteRepository;
        this.favoriteMapper = favoriteMapper;
        this.userService = userService;
        this.productService = productService;
    }

    @Override
    public FavoriteDTO addFavorite(Long userId, Long productId) {

        ValidationUtils.validateId(userId, "User ID");
        ValidationUtils.validateId(productId, "Product ID");

        if (favoriteRepository.existsByUser_IdAndProduct_Id(userId, productId)) {
            throw new FavoriteAlreadyExistsException("Already in favorites");
        }

        User user = userService.getUserByIdEntity(userId);
        Product product = productService.getProductByIdEntity(productId);

        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setProduct(product);

        return favoriteMapper.toDTO(favoriteRepository.save(favorite));
    }

    @Override
    @Transactional
    public void removeFavorite(Long userId, Long productId) {

        ValidationUtils.validateId(userId, "User ID");
        ValidationUtils.validateId(productId, "Product ID");

        if (!favoriteRepository.existsByUser_IdAndProduct_Id(userId, productId)) {
            throw new FavoriteNotFoundException("Favorite not found");
        }

        favoriteRepository.deleteByUser_IdAndProduct_Id(userId, productId);
    }

    @Override
    public List<FavoriteDTO> getFavoritesByUserId(Long userId) {

        ValidationUtils.validateId(userId, "User ID");

        return favoriteRepository.findByUser_IdOrderByIdAsc(userId)
                .stream()
                .map(favoriteMapper::toDTO)
                .toList();
    }
}