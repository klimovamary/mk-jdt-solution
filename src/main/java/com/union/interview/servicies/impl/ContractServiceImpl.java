package com.union.interview.servicies.impl;

import com.union.interview.entities.ContractEntity;
import com.union.interview.entities.ProviderEntity;
import com.union.interview.entities.ServiceEntity;
import com.union.interview.entities.Status;
import com.union.interview.repositories.ContractRepository;
import com.union.interview.repositories.ProviderRepository;
import com.union.interview.repositories.ServiceRepository;
import com.union.interview.servicies.ContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContractServiceImpl implements ContractService {

    @Autowired
    private ContractRepository contractRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private ProviderRepository providerRepository;

    @Override
    public ContractEntity createContract(String ico, String serviceCode, int quantity) {

        Optional<ServiceEntity> serviceEntityOpt = serviceRepository.findByCode(serviceCode);

        if(serviceEntityOpt.isEmpty()) {
            throw new RuntimeException("Service not found: " + serviceCode);
        }

        Optional<ProviderEntity> providerEntityOpt = providerRepository.findByIco(ico);

        if(providerEntityOpt.isEmpty()) {
            throw new RuntimeException("Provider not found: " + ico);
        }

        double contractValue = serviceEntityOpt.get().getUnitPrice() * quantity;

        ContractEntity contractEntity = ContractEntity.builder()
                .quantity(quantity)
                .totalPrice(contractValue)
                .service(serviceEntityOpt.get())
                .provider(providerEntityOpt.get())
                .status(Status.ACTIVE)
                .build();
        ContractEntity created = contractRepository.save(contractEntity);
//        String insertContractSql = "INSERT INTO contracts (provider_id, service_id,  quantity, total_price, status) " +
//                "VALUES (" + providerId + ", " + serviceId  + ", " + quantity + ", "+contractValue+" , 'ACTIVE')";
//        KeyHolder keyHolder = new GeneratedKeyHolder();
//
//        jdbcTemplate.update(connection -> {
//            PreparedStatement ps = connection.prepareStatement(
//                    insertContractSql,
//                    Statement.RETURN_GENERATED_KEYS
//            );
//            return ps;
//        }, keyHolder);

//        long contractId = keyHolder.getKey().longValue();

        return created;
    }

    @Override
    public List<ContractEntity> getContracts() {
        return contractRepository.findAll();
    }

    public Optional<ContractEntity> getContract(Long id) {
        return contractRepository.findById(id);
    }
}
