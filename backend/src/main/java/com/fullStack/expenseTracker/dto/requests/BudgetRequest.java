package com.fullStack.expenseTracker.dto.requests;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BudgetRequest {

    @NotNull(message = "User id is required!")
    @Positive(message = "User id must be a positive number!")
    private Long userId;

    @NotNull(message = "Budget amount is required!")
    @DecimalMin(value = "0.01", message = "Budget amount must be greater than 0!")
    @DecimalMax(value = "9999999.99", message = "Budget amount cannot exceed 9,999,999.99!")
    private Double amount;
}
