package com.example.BTVNBUOI3.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
@Getter
@Setter
public class UpdateStudentRequest {

    @NotBlank(message = "Tên không được để trống")
    private String name;

    @Email(message = "Email không hợp lệ")
    private String email;

    @Pattern(regexp = "0\\d{9}", message = "SĐT không hợp lệ")
    private String phone;

    @Past(message = "Ngày sinh phải là quá khứ")
    private LocalDate dateOfBirth;

    @DecimalMin("0.0")
    @DecimalMax("4.0")
    private Double gpa;

    private String major;

    @Min(1)
    @Max(6)
    private Integer year;
}