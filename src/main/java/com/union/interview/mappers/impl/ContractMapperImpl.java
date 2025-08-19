package com.union.interview.mappers.impl;

import com.union.interview.dto.ContractDTO;
import com.union.interview.dto.ProviderDTO;
import com.union.interview.dto.ServiceDTO;
import com.union.interview.entities.ContractEntity;
import com.union.interview.entities.ProviderEntity;
import com.union.interview.entities.ServiceEntity;
import com.union.interview.mappers.Mapper;
import org.springframework.stereotype.Component;

@Component
public class ContractMapperImpl implements Mapper<ContractEntity, ContractDTO> {

    private final Mapper<ProviderEntity, ProviderDTO> providerMapper;
    private final Mapper<ServiceEntity, ServiceDTO> serviceMapper;

    public ContractMapperImpl(Mapper<ProviderEntity, ProviderDTO> providerMapper, Mapper<ServiceEntity, ServiceDTO> serviceMapper) {
        this.providerMapper = providerMapper;
        this.serviceMapper = serviceMapper;
    }

    @Override
    public ContractEntity toEntity(ContractDTO dto) {
        return ContractEntity.builder()
                .id(dto.getId())
                .totalPrice(dto.getTotalPrice())
                .quantity(dto.getQuantity())
                .status(dto.getStatus())
                .provider(providerMapper.toEntity(dto.getProvider()))
                .service(serviceMapper.toEntity(dto.getService()))
                .build();
    }

    @Override
    public ContractDTO toDTO(ContractEntity entity) {
        return ContractDTO.builder()
                .id(entity.getId())
                .totalPrice(entity.getTotalPrice())
                .quantity(entity.getQuantity())
                .status(entity.getStatus())
                .provider(providerMapper.toDTO(entity.getProvider()))
                .service(serviceMapper.toDTO(entity.getService()))
                .build();
    }
}
