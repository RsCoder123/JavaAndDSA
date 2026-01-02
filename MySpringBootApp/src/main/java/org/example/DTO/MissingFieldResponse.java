package org.example.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class MissingFieldResponse {
        private String customerId;
        private List<String> missingFields;
}
