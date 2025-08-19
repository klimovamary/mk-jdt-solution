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
@Table(name = "services")
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    Long id;

    @Column(name="code", unique = true, nullable = false)
    String code;

    @Column(name="name", nullable = false)
    String name;

    @Column(name="unit_price", nullable = false)
    Double unitPrice;
}
