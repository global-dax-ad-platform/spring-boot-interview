package com.global.dax.interview.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.global.dax.interview.model.item.Item;
import com.global.dax.interview.model.item.ItemStatus;
import com.global.dax.interview.repository.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.math.BigDecimal;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class ItemControllerTest {

    private MockMvc mockMvc;
    @Autowired private ItemRepository itemRepository;
    @Autowired private WebApplicationContext webApplicationContext;


    @BeforeEach
    void beforeEach() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();
        itemRepository.truncate();
        itemRepository.save(Item.builder()
                                        .id(1)
                                        .name("Widget")
                                        .basketId(1)
                                        .quantity(2)
                                        .price(new BigDecimal("9.99"))
                                        .status(ItemStatus.RESERVED)
                                        .build());
    }

    @Test
    void getItemById_returnsItem() throws Exception {
        mockMvc.perform(get("/item/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Widget"))
                .andExpect(jsonPath("$.quantity").value(2))
                .andExpect(jsonPath("$.status").value("RESERVED"));
    }

    @Test
    void getItemById_returnsNotFound_whenItemDoesNotExist() throws Exception {
        mockMvc.perform(get("/item/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Item with id 99 not found"));
    }
}
