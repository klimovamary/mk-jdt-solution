package com.union.interview.repositories;

import com.union.interview.entities.ContractEntity;
import com.union.interview.entities.ProviderEntity;
import com.union.interview.entities.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ContractRepository extends JpaRepository<ContractEntity, Long> {

    @Modifying
    @Transactional
    @Query(value = "UPDATE ContractEntity SET status = ?1 WHERE provider = ?2")
    void updateStatusByProvider( Status status, ProviderEntity provider);
}
