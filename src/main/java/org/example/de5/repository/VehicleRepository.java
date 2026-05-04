package org.example.de5.repository;

import org.example.de5.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle,Long> {
    @Query("SELECT v FROM Vehicle v WHERE " +
           "(:keyword IS NULL OR LOWER(v.licensePlate) LIKE %:keyword%) AND " +
           "(:category IS NULL OR v.category.id = :category) AND " +
           "(:isActive IS NULL OR v.isActive = :isActive)")
    List<Vehicle> findAllWithFilter(@Param("keyword") String keyword, @Param("category") Long category, @Param("isActive") Boolean isActive);

}
