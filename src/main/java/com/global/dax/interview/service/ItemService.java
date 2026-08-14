package com.global.dax.interview.service;

import com.global.dax.interview.model.item.Item;
import com.global.dax.interview.repository.ItemRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
@Slf4j
public class ItemService {

    private final ItemRepository itemRepository;

    public Item getItemById(Integer id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Item with id " + id + " not found"));
    }
}
