package com.example.haltt7_sd20303.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EmployeeResponse {

    private String name;
    private String email;
    private double sallary;
    private String isbn;

}
