package com.sanabel.sanabel_shop.repository.mapper;

import com.sanabel.sanabel_shop.dto.FavoriteDTO;
import com.sanabel.sanabel_shop.dto.ProductDTO;
import com.sanabel.sanabel_shop.model.Favorite;
import com.sanabel.sanabel_shop.model.Product;
import com.sanabel.sanabel_shop.model.User;
import org.springframework.stereotype.Component;

@Component
public class FavoriteMapper {

    public FavoriteDTO toDTO(Favorite favorite) {
        if (favorite == null) return null;

        Product product = favorite.getProduct();

        ProductDTO productDTO = null;

        if (product != null) {
            productDTO = new ProductDTO(
                    product.getId(),
                    product.getProductName(),
                    product.getProductPhoto(),
                    product.getProductPrice(),
                    product.getStock(),
                    product.getProductDescription(),
                    product.getIngredients(),
                    product.getExpirationDate(),
                    product.getWeight(),
                    product.getCategory()
            );
        }

        return new FavoriteDTO(
                favorite.getId(),
                favorite.getUser() != null ? favorite.getUser().getId() : null,
                productDTO
        );
    }

    public Favorite toEntity(FavoriteDTO dto, User user, Product product) {
        if (dto == null) return null;
        if (user == null) throw new IllegalArgumentException("User cannot be null for favorite");
        if (product == null) throw new IllegalArgumentException("Product cannot be null for favorite");

        Favorite fav = new Favorite();
        fav.setUser(user);
        fav.setProduct(product);

        if (dto.getId() != null) {
            fav.setId(dto.getId());
        }

        return fav;
    }
}