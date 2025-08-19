package com.union.interview.dto;

import com.union.interview.entities.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractDTO {

    Long id;
    Integer quantity;
    Double totalPrice;
    Status status;
    ProviderDTO provider;
    ServiceDTO service;

}
