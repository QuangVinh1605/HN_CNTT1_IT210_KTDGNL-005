package org.example.de5.controller;

import org.example.de5.model.ServiceCategory;
import org.example.de5.model.Vehicle;
import org.example.de5.service.ServiceCategoryService;
import org.example.de5.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/vehicles")
public class VehicleController {
    
    @Autowired
    private VehicleService vehicleService;
    
    @Autowired
    private ServiceCategoryService categoryService;
    
    @GetMapping
    public String listVehicles(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "10") int size,
                              @RequestParam(required = false) String keyword,
                              @RequestParam(required = false) Long category,
                              @RequestParam(required = false) Boolean isActive,
                              Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Vehicle> vehicles = vehicleService.findAll(pageable);
        
        model.addAttribute("vehicles", vehicles);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedIsActive", isActive);
        model.addAttribute("currentPage", page);
        
        return "vehicles/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        model.addAttribute("categories", categoryService.findAll());
        return "vehicles/form";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        var vehicle = vehicleService.findById(id);
        if (vehicle.isPresent()) {
            model.addAttribute("vehicle", vehicle.get());
            model.addAttribute("categories", categoryService.findAll());
            return "vehicles/form";
        }
        return "redirect:/vehicles";
    }
    
    @PostMapping("/save")
    public String saveVehicle(@ModelAttribute Vehicle vehicle, 
                             BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            return "vehicles/form";
        }
        vehicleService.save(vehicle);
        return "redirect:/vehicles";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteById(id);
        return "redirect:/vehicles";
    }
}
