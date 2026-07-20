package com.global.dax.interview.validation;

import com.global.dax.interview.model.basket.Basket;
import com.global.dax.interview.model.basket.BasketStatus;

import java.util.Optional;

/**
 * Reusable validation rules for Basket entities.
 * Each rule method returns Optional.empty() if valid, or Optional<ValidationError> if invalid.
 */
public final class BasketValidationRules {

    private static final String BASKET_LINE_FIELD = "basket";

    public static Optional<ValidationError> validateIsDraft(final Basket basket) {
        if (basket.getStatus() != BasketStatus.DRAFT) {
            return Optional.of(new ValidationError(
                    BASKET_LINE_FIELD,
                    "Basket must be in DRAFT status"
            ));
        }
        return Optional.empty();
    }
}
