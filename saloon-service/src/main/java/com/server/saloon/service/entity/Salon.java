package com.server.saloon.service.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "salons")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Salon {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "saloon_sequence")
    @SequenceGenerator(name = "saloon_sequence", sequenceName = "saloon_sequence", allocationSize = 1)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ElementCollection
    private List<String> images;
    @Column(nullable = false)
    private String phone;
    @Column(nullable = false,unique = true)
    private String email;
    @Column(nullable = false)
    private String address;
    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private Long ownerId;
    @Column(nullable = false)
    private LocalTime openTime;
 @Column(nullable = false)
    private LocalTime closeTime;

    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
