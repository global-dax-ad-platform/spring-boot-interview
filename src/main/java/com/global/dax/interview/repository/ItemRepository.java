package com.global.dax.interview.repository;

import com.global.dax.interview.model.item.Item;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ItemRepository {

    private final Map<Integer, Item> storage = new ConcurrentHashMap<>();
    private Integer nextId = 1;

    public Item save(Item item) {
        if (item.getId() == null) {
            item.setId(nextId++);
        }
        storage.put(item.getId(), item);
        return item;
    }

    public Optional<Item> findById(Integer id) {
        return Optional.ofNullable(storage.get(id));
    }

    public void truncate() {
        storage.clear();
        nextId = 1;
    }
}
