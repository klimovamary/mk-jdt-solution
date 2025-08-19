package com.union.interview.servicies;

import com.union.interview.entities.ContractEntity;

import java.util.List;
import java.util.Optional;

public interface ContractService {

    ContractEntity createContract(String ico, String serviceCode, int quantity);

    List<ContractEntity> getContracts();

    Optional<ContractEntity> getContract(Long id);
}
