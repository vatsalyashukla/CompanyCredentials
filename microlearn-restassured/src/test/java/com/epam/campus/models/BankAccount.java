package com.epam.campus.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BankAccount {
    private Integer id;
    @NonNull
    private String name;
    @NonNull
    private double balance;
    private User user;
    private Operation[] operations;
}
