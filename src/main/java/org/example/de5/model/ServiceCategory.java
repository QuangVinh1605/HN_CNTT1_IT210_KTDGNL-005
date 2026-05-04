package org.example.de5.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.Set;

@Entity
@Table(name = "service_category")
public class ServiceCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Name is required")
    @Column(name = "name", nullable = false)
    private String name;
    @NotNull(message = "Base fare is required")
    @Column(name = "base_fare", nullable = false)
    private Double baseFare;
    @OneToMany(mappedBy = "category", cascade = CascadeType.PERSIST,fetch = FetchType.LAZY)
    private Set<Vehicle> vehicles= new java.util.HashSet<>();

    public ServiceCategory() {
    }

    public ServiceCategory(String name, Double baseFare) {
        this.name = name;
        this.baseFare = baseFare;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(Double baseFare) {
        this.baseFare = baseFare;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(Set<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }
}
