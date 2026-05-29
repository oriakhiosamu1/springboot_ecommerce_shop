package com.joyboy.joyboydreamshops.Controllers.CartController;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.joyboy.joyboydreamshops.Response.ApiResponse;
import com.joyboy.joyboydreamshops.model.Cart;
import com.joyboy.joyboydreamshops.service.CartService;

import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    @GetMapping("/{cartId}")
    public ResponseEntity<ApiResponse> getCart(@PathVariable Long cartId){
        Cart cart = cartService.getCart(cartId);
        try {
            return ResponseEntity.ok(new ApiResponse("success", cart));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ApiResponse(e.getMessage(), null));
        }
    }

    @DeleteMapping("/{cartId}")
    public ResponseEntity<ApiResponse> clearCart(@PathVariable Long cartId){
        try {
            cartService.clearCart(cartId);
            return ResponseEntity.ok(new ApiResponse("success", "Cart deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ApiResponse(e.getMessage(), null));
        }
    }

    @GetMapping("/total-amount/{cartId}")
    public ResponseEntity<ApiResponse> getTotalPrice( @PathVariable Long cartId){
        try{
            BigDecimal totalAmount = cartService.getTotalPrice(cartId);
            return ResponseEntity.ok(new ApiResponse("success", totalAmount));
        }catch(Exception e){
            return ResponseEntity.status(500).body(new ApiResponse(e.getMessage(), null));
        }
    }
}
