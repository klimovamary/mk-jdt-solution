package com.union.interview.controllers;

import com.union.interview.dto.ContractDTO;
import com.union.interview.entities.ContractEntity;
import com.union.interview.mappers.Mapper;
import com.union.interview.servicies.ContractService;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/contracts")
public class ContractController {

    private final ContractService contractService;

    private final Mapper<ContractEntity, ContractDTO> mapper;

    public ContractController(ContractService contractService, Mapper<ContractEntity, ContractDTO> mapper) {
        this.contractService = contractService;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<String> createContract(@RequestBody Map<String, Object> request) {
        try {

            String providerIco = (String) request.get("providerIco");
            if (providerIco == null || providerIco.length() != 8) {
                return ResponseEntity.badRequest().body("Invalid ICO format");
            }


            String serviceCode = (String) request.get("serviceCode");
            int quantity = (Integer) request.get("quantity");

            ContractEntity contractEntity = contractService.createContract(providerIco, serviceCode, quantity);

            return ResponseEntity.ok("Contract created with ID: " + contractEntity.getId());

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractDTO> getContract(@PathVariable long id) {
        try {

            Optional<ContractEntity> contractEntity = contractService.getContract(id);

            return contractEntity.map(entity -> ResponseEntity.ok(mapper.toDTO(entity)))
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();

        }
    }
    @GetMapping
    public ResponseEntity<List<ContractDTO>> getContracts() {
        try {
            List<ContractEntity> contracts = contractService.getContracts();

            List<ContractDTO> contractDTOList = contracts.stream()
                    .map(mapper::toDTO)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(contractDTOList);

        } catch (EmptyResultDataAccessException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();

        }
    }


}
