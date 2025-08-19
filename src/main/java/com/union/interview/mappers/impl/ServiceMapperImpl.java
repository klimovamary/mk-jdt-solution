package com.union.interview.mappers.impl;

import com.union.interview.dto.ServiceDTO;
import com.union.interview.entities.ServiceEntity;
import com.union.interview.mappers.Mapper;
import org.springframework.stereotype.Component;

@Component
public class ServiceMapperImpl implements Mapper<ServiceEntity, ServiceDTO> {
    @Override
    public ServiceEntity toEntity(ServiceDTO serviceDTO) {
        return ServiceEntity.builder()
//                .id(serviceDTO.getId())
                .name(serviceDTO.getName())
                .unitPrice(serviceDTO.getUnitPrice())
                .code(serviceDTO.getCode())
                .build();
    }

    @Override
    public ServiceDTO toDTO(ServiceEntity serviceEntity) {
        return ServiceDTO.builder()
//                .id(serviceEntity.getId())
                .name(serviceEntity.getName())
                .unitPrice(serviceEntity.getUnitPrice())
                .code(serviceEntity.getCode())
                .build();
    }
}
