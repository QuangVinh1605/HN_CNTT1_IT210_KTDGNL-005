package org.example.de5.service;

import org.example.de5.model.ServiceCategory;
import org.example.de5.repository.ServiceCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceCategoryService {
    
    @Autowired
    private ServiceCategoryRepository repository;
    
    public List<ServiceCategory> findAll() {
        return repository.findAll();
    }
    
    public Optional<ServiceCategory> findById(Long id) {
        return repository.findById(id);
    }
    
    public ServiceCategory save(ServiceCategory category) {
        return repository.save(category);
    }
    
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
    
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }
}
