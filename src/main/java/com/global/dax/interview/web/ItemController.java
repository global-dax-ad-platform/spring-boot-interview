package com.global.dax.interview.web;

import com.global.dax.interview.model.item.Item;
import com.global.dax.interview.service.ItemService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/item")
@AllArgsConstructor
@Slf4j
public class ItemController {

    private final ItemService itemService;

    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Integer id) {
        log.info("GET /item/{} called", id);
        final var item = itemService.getItemById(id);
        return ResponseEntity.ok(item);
    }


}
