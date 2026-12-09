package com.server.saloon.service.repository;

import com.server.saloon.service.entity.Salon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SaloonRepository extends JpaRepository<Salon, Long> {
    Optional<Salon> findByOwnerId(Long ownerId);

    @Query(
            "SELECT s FROM Saloon s WHERE " +
                    "LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
                    "LOWER(s.city) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
                    "LOWER(s.address) LIKE LOWER(CONCAT('%', :keyword, '%'))"
    )
    List<Salon> searchSaloons(@Param("keyword") String keyword);
}
