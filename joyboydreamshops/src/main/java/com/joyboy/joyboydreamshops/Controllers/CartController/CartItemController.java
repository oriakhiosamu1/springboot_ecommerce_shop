package com.joyboy.joyboydreamshops.Controllers.CartController;

import com.joyboy.joyboydreamshops.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.joyboy.joyboydreamshops.Response.ApiResponse;
import com.joyboy.joyboydreamshops.service.CartItemService;
import com.joyboy.joyboydreamshops.service.ICartService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cartItem")
public class CartItemController {
    private final CartService cartService;
    private final CartItemService cartItemService;
    private final ICartService iCartService;


    // CartItemController(CartService cartService) {
    //     this.cartService = cartService;
    // }


    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addItemToCart(@RequestParam Long cartId, @RequestParam Long productId, @RequestParam Integer quantity){
        try {
            if(cartId == null ){
                cartId = cartService.initialiseNewCart();
            }
            cartItemService.addItemToCart(cartId, productId, quantity);
            return ResponseEntity.ok(new ApiResponse("Item added to cart", null));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ApiResponse("Error adding item to cart: " + e.getMessage(), null));
        }
    }

    @PostMapping("/remove/{cartId}/{productId}")
    public ResponseEntity<ApiResponse> removeItemFromCart(@PathVariable Long cartId, @PathVariable Long productId){
        try {
            cartItemService.removeItemFromCart(cartId, productId);
            return ResponseEntity.ok(new ApiResponse("Item removed from cart", null));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ApiResponse("Error removing item from cart: " + e.getMessage(), null));
        }
    }

    @PutMapping("/{cartId}/{productId}/updateQuantity")
    public ResponseEntity<ApiResponse> updateItemQuantity(@PathVariable Long cartId, @PathVariable Long productId, @RequestParam Integer quantity){
        try {
            cartItemService.updateItemQuantity(cartId, productId, quantity);
            return ResponseEntity.ok(new ApiResponse("Item quantity updated", null));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ApiResponse("Error updating item quantity: " + e.getMessage(), null));
        }
    }


}
