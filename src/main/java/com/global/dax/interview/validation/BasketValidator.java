package com.global.dax.interview.validation;

import static com.global.dax.interview.validation.BasketValidationRules.validateIsDraft;

import java.util.ArrayList;
import java.util.List;

import com.global.dax.interview.exception.ValidationException;
import com.global.dax.interview.model.basket.Basket;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class BasketValidator {

    public void validateCreate(final Basket basket) {
        final List<ValidationError> errors = new ArrayList<>();
        validateIsDraft(basket).ifPresent(errors::add);


        if (!errors.isEmpty()) {
            throw new ValidationException("Basket creation validation failed", errors);
        }
    }
}
