package com.codingshuttle.anuj.module2RestApi.dtos;

import com.codingshuttle.anuj.module2RestApi.annotations.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
    private Long id;

    //    @NotNull(message = "Required field in Employee: name")
//    @NotBlank(message = "name of the employee cannot be empty")
    @NotEmpty(message = "name is required")
    @Size(min = 3, max = 10, message = "number of character in name should be in the range: [3,10]")
    private String name;

    @NotBlank(message = "email is required")
    @Email(message = "email should be a valid email")
    private String email;

    @NotNull
    @Min(value = 18, message = "minimum age should be 18")
    @Max(value = 80, message = "maximum age should be 80")
    private Integer age;

    @NotBlank(message = "role is required")
//    @Pattern(regexp = "^(ADMIN|USER)$", message = "Role of employee can be USER or ADMIN")
    @EmployeeRoleValidation
    private String role; //ADMIN/USER

    @NotNull(message = "salary is required")
    @Positive(message = "salary should be in positive")
    @Digits(integer = 6, fraction = 2, message = "salary can be in the form xxxx.yy")
    @DecimalMin(value = "100.50")
    @DecimalMax(value = "100000.99")
    private Double salary;

    //    @Past(message = "DOJ should be in Past")
    @PastOrPresent(message = "DOJ should be in Past or Present")
    private LocalDate dateOfJoining;

    @AssertTrue(message = "Employee must be active")
    @JsonProperty("isActive")
    private Boolean isActive;
}
