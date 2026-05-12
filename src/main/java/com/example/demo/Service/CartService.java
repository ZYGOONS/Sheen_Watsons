package com.example.demo.Service;

import com.example.demo.Model.CartItem;
import com.example.demo.Model.Product;
import com.example.demo.Model.User;
import com.example.demo.Repository.CartItemRepository;
import com.example.demo.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartItemRepository cartItemRepository, ProductRepository productRepository) {
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    public List<CartItem> getCartItems(User user) {
        return cartItemRepository.findByUser(user);
    }

    @Transactional
    public void addToCart(User user, Long productId, Integer quantity) {
        if (quantity == null || quantity < 1) {
            quantity = 1;
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found."));

        if (!Boolean.TRUE.equals(product.getAvailable())) {
            throw new IllegalArgumentException("Product is not available.");
        }

        int finalQuantity = quantity;
        CartItem cartItem = cartItemRepository.findByUserAndProduct(user, product)
                .map(existingItem -> {
                    existingItem.setQuantity(existingItem.getQuantity() + finalQuantity);
                    return existingItem;
                })
                .orElse(new CartItem(user, product, finalQuantity));

        cartItemRepository.save(cartItem);
    }

    @Transactional
    public void updateQuantity(User user, Long cartItemId, Integer quantity) {
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new IllegalArgumentException("Cart item not found."));

        if (!item.getUser().getUserId().equals(user.getUserId())) {
            throw new IllegalArgumentException("This cart item does not belong to your account.");
        }

        if (quantity == null || quantity < 1) {
            cartItemRepository.delete(item);
        } else {
            item.setQuantity(quantity);
            cartItemRepository.save(item);
        }
    }

    @Transactional
    public void removeItem(User user, Long cartItemId) {
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new IllegalArgumentException("Cart item not found."));

        if (!item.getUser().getUserId().equals(user.getUserId())) {
            throw new IllegalArgumentException("This cart item does not belong to your account.");
        }

        cartItemRepository.delete(item);
    }

    public BigDecimal getCartTotal(User user) {
        return getCartItems(user).stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public long getCartCount(User user) {
        return cartItemRepository.countByUser(user);
    }

    @Transactional
    public void clearCart(User user) {
        cartItemRepository.deleteByUser(user);
    }
}
