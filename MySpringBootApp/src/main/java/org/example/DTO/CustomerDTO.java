package org.example.DTO;

import lombok.Data;

@Data
public class CustomerDTO {
    private String customerId;
    private NameDTO name;
    private AdressDTO address;
    private EmploymentDTO employment;
}
