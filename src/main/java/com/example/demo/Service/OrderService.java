package com.example.demo.Service;

import com.example.demo.Model.CartItem;
import com.example.demo.Model.CustomerOrder;
import com.example.demo.Model.OrderItem;
import com.example.demo.Model.Product;
import com.example.demo.Model.User;
import com.example.demo.Repository.CartItemRepository;
import com.example.demo.Repository.CustomerOrderRepository;
import com.example.demo.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final CustomerOrderRepository customerOrderRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final CartService cartService;

    public OrderService(CustomerOrderRepository customerOrderRepository,
                        CartItemRepository cartItemRepository,
                        ProductRepository productRepository,
                        CartService cartService) {
        this.customerOrderRepository = customerOrderRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.cartService = cartService;
    }

    public List<CustomerOrder> getOrders(User user) {
        return customerOrderRepository.findByUserOrderByCreatedAtDesc(user);
    }

    @Transactional
    public CustomerOrder checkout(User user,
                                  String deliveryAddress,
                                  String paymentMethod,
                                  String fulfillmentOption,
                                  String branchName) {
        List<CartItem> cartItems = cartItemRepository.findByUser(user);

        if (cartItems.isEmpty()) {
            throw new IllegalArgumentException("Your bag is empty.");
        }

        CustomerOrder order = new CustomerOrder();
        order.setUser(user);
        order.setDeliveryAddress(deliveryAddress == null || deliveryAddress.isBlank() ? user.getCompleteAddress() : deliveryAddress.trim());
        order.setPaymentMethod(paymentMethod);
        order.setFulfillmentOption(fulfillmentOption == null || fulfillmentOption.isBlank() ? "Delivery" : fulfillmentOption);
        order.setBranchName(branchName == null || branchName.isBlank() ? "Watsons Demo Online" : branchName);
        order.setOrderStatus("PENDING");

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem cartItem : cartItems) {
            Product product = cartItem.getProduct();

            if (product.getStockQuantity() < cartItem.getQuantity()) {
                throw new IllegalArgumentException(product.getProductName() + " does not have enough stock.");
            }

            product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
            productRepository.save(product);

            OrderItem orderItem = new OrderItem(product, cartItem.getQuantity(), product.getPrice());
            order.addOrderItem(orderItem);
            total = total.add(orderItem.getSubtotal());
        }

        order.setTotalAmount(total);
        CustomerOrder savedOrder = customerOrderRepository.save(order);
        cartService.clearCart(user);

        return savedOrder;
    }
}
