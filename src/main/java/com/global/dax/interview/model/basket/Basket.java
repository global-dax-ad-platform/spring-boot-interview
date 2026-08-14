package com.global.dax.interview.model.basket;

import com.global.dax.interview.model.DeliveryType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class Basket {

    private Integer id;
    @NotNull private BasketStatus status;
    @NotNull private DeliveryType deliveryType;
    @NotNull private Integer customerId;
}
