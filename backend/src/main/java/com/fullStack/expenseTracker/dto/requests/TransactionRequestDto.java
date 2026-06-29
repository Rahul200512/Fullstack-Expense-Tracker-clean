package com.fullStack.expenseTracker.dto.requests;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@AllArgsConstructor
@Data
public class TransactionRequestDto {

    @NotBlank(message = "User email is required!")
    @Email(message = "Invalid email format!")
    private String userEmail;

    @Positive(message = "Category id must be a positive number!")
    private int categoryId;

    @NotBlank(message = "Description is required!")
    @Size(min = 1, max = 50, message = "Description must be between 1 and 50 characters!")
    private String description;

    @NotNull(message = "Amount is required!")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0!")
    @DecimalMax(value = "9999999.99", message = "Amount cannot exceed 9,999,999.99!")
    private Double amount;

    @NotNull(message = "Date is required!")
    @PastOrPresent(message = "Date cannot be in the future!")
    private LocalDate date;

}
