package com.global.dax.interview.repository;

import com.global.dax.interview.model.basket.Basket;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class BasketRepository {

    private final Map<Integer, Basket> storage = new ConcurrentHashMap<>();
    private Integer nextId = 1;

    public Basket save(Basket basket) {
        if (basket.getId() == null) {
            basket.setId(nextId++);
        }
        storage.put(basket.getId(), basket);
        return basket;
    }

    public Optional<Basket> findById(Integer id) {
        return Optional.ofNullable(storage.get(id));
    }

    public void truncate() {
        storage.clear();
        nextId = 1;
    }

}
