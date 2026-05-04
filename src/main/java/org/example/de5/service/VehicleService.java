package org.example.de5.service;

import org.example.de5.model.Vehicle;
import org.example.de5.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {
    
    @Autowired
    private VehicleRepository repository;
    
    public Page<Vehicle> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }
    
    public List<Vehicle> findAllWithFilter(String keyword, Long category, Boolean isActive) {
        return repository.findAllWithFilter(keyword, category, isActive);
    }
    
    public Optional<Vehicle> findById(Long id) {
        return repository.findById(id);
    }
    
    public Vehicle save(Vehicle vehicle) {
        return repository.save(vehicle);
    }
    
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
    
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }
}
