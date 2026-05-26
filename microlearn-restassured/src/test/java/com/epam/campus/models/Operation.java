package com.epam.campus.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Operation {
    private Integer id;
    private String date;
    private double amount;
    private String description;
    private BankAccount bankAccount;
    private Label[] labels;
}
