package com.union.interview.mappers.impl;

import com.union.interview.dto.ProviderDTO;
import com.union.interview.entities.ProviderEntity;
import com.union.interview.mappers.Mapper;
import org.springframework.stereotype.Component;

@Component
public class ProviderMapperImpl implements Mapper<ProviderEntity, ProviderDTO> {
    @Override
    public ProviderEntity toEntity(ProviderDTO providerDTO) {
        return ProviderEntity.builder()
                .name(providerDTO.getName())
                .ico(providerDTO.getIco())
                .providerType(providerDTO.getProviderType())
                .providerStatus(providerDTO.getStatus())
                .build();
    }

    @Override
    public ProviderDTO toDTO(ProviderEntity providerEntity) {
        return ProviderDTO.builder()
                .name(providerEntity.getName())
                .ico(providerEntity.getIco())
                .providerType(providerEntity.getProviderType())
                .status(providerEntity.getProviderStatus())
                .build();
    }
}
