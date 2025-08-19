package com.union.interview.controllers;

import com.union.interview.dto.ProviderDTO;
import com.union.interview.entities.ProviderEntity;
import com.union.interview.entities.Status;
import com.union.interview.mappers.Mapper;
import com.union.interview.servicies.ProviderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/providers")
public class ProviderController {

    private final ProviderService providerService;
    private final Mapper<ProviderEntity, ProviderDTO> mapper;

    public ProviderController(ProviderService providerService, Mapper<ProviderEntity, ProviderDTO> mapper) {
        this.providerService = providerService;
        this.mapper = mapper;
    }

    @PatchMapping("/{ico}/status")
    public ResponseEntity<String> updateProviderStatus(@PathVariable String ico, @RequestBody Map<String, String> request) {
        try {
            if (!providerService.isExists(ico)) {
                return ResponseEntity.badRequest().body("Provider not found: " + ico);
            }

            String newStatus = request.get("status");
            Status status;
            try{
                status = Status.valueOf(newStatus);
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body("Invalid status");
            }

            ProviderEntity updated = providerService.updateStatus(ico, status);


            if (updated == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok("Provider status updated");

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

}
