package com.global.dax.interview.service;

import com.global.dax.interview.model.basket.Basket;
import com.global.dax.interview.repository.BasketRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
@Slf4j
public class BasketService {

    private final BasketRepository basketRepository;

    public Basket getBasketById(Integer id) {
        return basketRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Basket with id " + id + " not found"));
    }

    public Integer createBasket(final Basket basket) {
        log.info("Creating basket for customer '{}'", basket.getCustomerId());
        return basketRepository.save(basket).getId();
    }
}
