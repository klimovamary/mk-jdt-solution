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
public class ProviderDTO {

    String ico;
    String name;
    String providerType;
    Status status;
}

