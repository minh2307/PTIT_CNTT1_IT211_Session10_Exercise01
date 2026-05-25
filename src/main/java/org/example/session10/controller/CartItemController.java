package org.example.session10.controller;

import jakarta.validation.Valid;
import org.example.session10.model.dto.CartItemCreateDTO;
import org.example.session10.service.CartItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/carts")
public class CartItemController {
    @Autowired
    private CartItemService cartItemService ;

    @PostMapping
    public ResponseEntity<?> addCartItem(@Valid @RequestBody CartItemCreateDTO cartItemCreateDTO) {
        return cartItemService.addCartItem(cartItemCreateDTO);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getCartItemByUserId(@PathVariable String userId) {
        return cartItemService.findAllByUserId(userId);
    }
}
