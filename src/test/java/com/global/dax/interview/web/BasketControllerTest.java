package com.global.dax.interview.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.global.dax.interview.model.DeliveryType;
import com.global.dax.interview.model.basket.Basket;
import com.global.dax.interview.model.basket.BasketStatus;
import com.global.dax.interview.repository.BasketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class BasketControllerTest {

    private MockMvc mockMvc;
    @Autowired private BasketRepository basketRepository;
    @Autowired private WebApplicationContext webApplicationContext;
    @Autowired private ObjectMapper objectMapper;

    @BeforeEach
    void beforeEach() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();

        basketRepository.truncate();
        basketRepository.save(Basket.builder()
                                         .status(BasketStatus.DRAFT)
                                         .deliveryType(DeliveryType.HOME_DELIVERY)
                                         .customerId(1)
                                         .build());
    }

    @Test
    void getBasketById_returnsBasket() throws Exception {
        mockMvc.perform(get("/basket/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.customerId").value(1))
                .andExpect(jsonPath("$.status").value("DRAFT"));
    }

    @Test
    void getBasketById_returnsNotFound_whenBasketDoesNotExist() throws Exception {
        mockMvc.perform(get("/basket/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Basket with id 99 not found"));
    }

    @Test
    void createBasket_returnsCreatedId() throws Exception {
        final var basket = Basket.builder()
                .status(BasketStatus.DRAFT)
                .deliveryType(DeliveryType.HOME_DELIVERY)
                .customerId(1)
                .build();

        mockMvc.perform(post("/basket")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(basket)))
                .andExpect(status().isOk())
                .andExpect(content().string("2"));
    }

    @Test
    void createBasket_returnsBadRequest_whenValidationFails() throws Exception {
        final var basket = Basket.builder()
                .status(BasketStatus.CONFIRMED)
                .deliveryType(DeliveryType.HOME_DELIVERY)
                .customerId(1)
                .build();

        mockMvc.perform(post("/basket")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(basket)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Basket creation validation failed"))
                .andExpect(jsonPath("$.errors[0].field").value("basket"))
                .andExpect(jsonPath("$.errors[0].message").value("Basket must be in DRAFT status"));
    }
}
