package org.example.de5.controller;

import org.example.de5.model.ServiceCategory;
import org.example.de5.service.ServiceCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/categories")
public class ServiceCategoryController {
    
    @Autowired
    private ServiceCategoryService service;
    
    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("categories", service.findAll());
        return "categories/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("category", new ServiceCategory());
        return "categories/form";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<ServiceCategory> category = service.findById(id);
        if (category.isPresent()) {
            model.addAttribute("category", category.get());
            return "categories/form";
        }
        return "redirect:/categories";
    }
    
    @PostMapping("/save")
    public String saveCategory(@ModelAttribute ServiceCategory category, 
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "categories/form";
        }
        service.save(category);
        return "redirect:/categories";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/categories";
    }
}
