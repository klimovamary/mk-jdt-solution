package com.union.interview.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "providers")
public class ProviderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    Long id;

    @Column(name = "ico", unique = true, nullable = false)
    String ico;

    @Column(name = "name", nullable = false)
    String name;

    @Column(name = "provider_type", nullable = false)
    String providerType;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    Status providerStatus;
}

