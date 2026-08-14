package com.global.dax.interview.web;

import com.global.dax.interview.model.basket.Basket;
import com.global.dax.interview.service.BasketService;
import com.global.dax.interview.validation.BasketValidator;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/basket")
@AllArgsConstructor
@Slf4j
public class BasketController {

    private final BasketService basketService;
    private final BasketValidator basketValidator;

    @GetMapping("/{id}")
    public ResponseEntity<Basket> getBasketById(@PathVariable Integer id) {
        log.info("GET /basket/{} called", id);
        final var basket = basketService.getBasketById(id);
        return ResponseEntity.ok(basket);
    }

    @PostMapping
    public ResponseEntity<Integer> createBasket(@RequestBody Basket basket) {
        log.info("POST /basket called");
        basketValidator.validateCreate(basket);
        final var basketId = basketService.createBasket(basket);
        return ResponseEntity.status(HttpStatus.OK).body(basketId);
    }

}
