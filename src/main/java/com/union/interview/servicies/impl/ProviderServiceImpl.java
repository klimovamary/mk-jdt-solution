package com.union.interview.servicies.impl;

import com.union.interview.entities.ProviderEntity;
import com.union.interview.entities.Status;
import com.union.interview.repositories.ContractRepository;
import com.union.interview.repositories.ProviderRepository;
import com.union.interview.servicies.ProviderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProviderServiceImpl implements ProviderService {

    @Autowired
    private ProviderRepository providerRepository;

    @Autowired
    private ContractRepository contractRepository;

    @Override
    public boolean isExists(String ico) {
        Optional<ProviderEntity> providerOpt = providerRepository.findByIco(ico);
        return providerOpt.isPresent();
    }

    @Override
    public ProviderEntity updateStatus(String ico, Status status) {
        Optional<ProviderEntity> providerOpt = providerRepository.findByIco(ico);
        if (providerOpt.isEmpty()) {
            return null;
        }

        ProviderEntity provider = providerOpt.get();
        provider.setProviderStatus(status);
        ProviderEntity saved = providerRepository.save(provider);

        contractRepository.updateStatusByProvider(status, saved);
        return saved;
    }
}
