package com.ecommerce.ecommerce_platform.service;

import com.ecommerce.ecommerce_platform.exception.ProductException;
import com.ecommerce.ecommerce_platform.model.Cart;
import com.ecommerce.ecommerce_platform.model.CartItem;
import com.ecommerce.ecommerce_platform.model.Product;
import com.ecommerce.ecommerce_platform.model.User;
import com.ecommerce.ecommerce_platform.repository.CartRepository;
import com.ecommerce.ecommerce_platform.request.AddItemRequest;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImplemetation implements CartService{

    private CartRepository cartRepository;
    private CartItemService cartItemService;
    private ProductService productService;

    public CartServiceImplemetation(CartRepository cartRepository , CartItemService cartItemService ,
        ProductService productService){
        this.cartRepository = cartRepository;
        this.cartItemService = cartItemService;
        this.productService = productService;
    }

    @Override
    public Cart createCart(User user) {
        Cart cart = new Cart();
        cart.setUser(user);
        return cartRepository.save(cart);
    }

    @Override
    public String addCartItem(Long userId, AddItemRequest req) throws ProductException {
        Cart cart = cartRepository.findByUserId(userId);
        Product product = productService.findProductById(req.getProductId());
        CartItem isPresent = cartItemService.isCartItemExist(cart,product,req.getSize(),userId);

        if(isPresent==null){
            CartItem cartItem = new CartItem();
            cartItem.setProduct(product);
            cartItem.setCart(cart);
            cartItem.setQuantity(req.getQuantity());
            cartItem.setUserId(userId);

            int price = req.getQuantity()*product.getDiscountedPrice();
            cartItem.setPrice(price);
            cartItem.setSize(req.getSize());

            CartItem createdCartItem = cartItemService.createCartItem(cartItem);
            cart.getCartItems().add(createdCartItem);
        }

        return "Item Add to Cart";
    }

    @Override
    public Cart findUserCart(Long userId) {
        return null;
    }
}
