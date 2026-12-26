package com.server.service.offering.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "service_offerings", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"name", "saloon_id", "category_id"}
        )}
)
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ServiceOffering {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "service_offering_sequence")
    @SequenceGenerator(name = "service_offering_sequence", sequenceName = "service_offering_sequence", allocationSize = 1)
    private Long id;

    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    private int duration;
    @Column(nullable = false)
    private int price;
    @Column(nullable = false)
    private Long saloonId;
    @Column(nullable = false)
    private Long categoryId;

    private String image;


}
