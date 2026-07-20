package com.global.dax.interview.model.item;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class Item {

    private Integer id;
    @NotNull private Integer basketId;
    @NotNull private String name;
    @NotNull private Integer quantity;
    @NotNull private BigDecimal price;
    @NotNull private ItemStatus status;
}
